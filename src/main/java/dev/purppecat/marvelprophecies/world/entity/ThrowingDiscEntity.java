package dev.purppecat.marvelprophecies.world.entity;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BasePressurePlateBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ButtonBlock;
import net.minecraft.world.level.block.LeverBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.common.Tags;
import org.jetbrains.annotations.Nullable;

public class ThrowingDiscEntity extends Projectile {
    private static final EntityDataAccessor<ItemStack> DATA_STACK = SynchedEntityData.defineId(ThrowingDiscEntity.class, EntityDataSerializers.ITEM_STACK);
    private static final EntityDataAccessor<Boolean> DATA_STUCK = SynchedEntityData.defineId(ThrowingDiscEntity.class, EntityDataSerializers.BOOLEAN);

    private static final double TRIDENT_GRAVITY = 0.06D;
    private static final double BOUNCE_DAMPING = 0.68D;
    private static final int RETURN_BOUNCE_GRACE_TICKS = 6;
    private static final int RETURN_EXTRA_BOUNCE_CAP = 3;

    private final Set<UUID> hitEntities = new HashSet<>();
    private final Map<BlockPos, Integer> tintedGlassHits = new HashMap<>();

    private float damage = 8.0F;
    private int maxOutwardTicks = 12;
    private int maxBounces = 3;
    private int bounces = 0;
    private boolean returning = false;
    private boolean hasReturnUpgrade = false;
    private boolean falling = false;
    private boolean stuck = false;
    private @Nullable BlockPos stuckBlockPos;

    public ThrowingDiscEntity(EntityType<? extends ThrowingDiscEntity> type, Level level) {
        super(type, level);
        this.setNoGravity(true);
    }

    public ThrowingDiscEntity(EntityType<? extends ThrowingDiscEntity> type, Level level, LivingEntity owner, ItemStack stack, float damage, int maxOutwardTicks, int maxBounces) {
        this(type, level);
        this.setOwner(owner);
        this.setPos(owner.getX(), owner.getEyeY() - 0.15D, owner.getZ());
        this.entityData.set(DATA_STACK, stack);
        this.damage = damage;
        this.maxOutwardTicks = maxOutwardTicks;
        this.maxBounces = maxBounces;
    }

    public ThrowingDiscEntity(Level level, LivingEntity owner, ItemStack stack, float damage, int maxOutwardTicks, int maxBounces) {
        this(MarvelPropheciesEntityTypes.THROWING_DISC.get(), level, owner, stack, damage, maxOutwardTicks, maxBounces);
    }

    public ItemStack getDiscItem() {
        return this.entityData.get(DATA_STACK);
    }

    public void setHasReturnUpgrade(boolean hasReturnUpgrade) {
        this.hasReturnUpgrade = hasReturnUpgrade;
    }

    public boolean hasReturnUpgrade() {
        return this.hasReturnUpgrade;
    }

    public boolean isStuck() {
        return this.level().isClientSide() ? this.entityData.get(DATA_STUCK) : this.stuck;
    }

    private void setStuck(boolean stuck) {
        this.stuck = stuck;
        this.entityData.set(DATA_STUCK, stuck);
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        builder.define(DATA_STACK, ItemStack.EMPTY);
        builder.define(DATA_STUCK, false);
    }

    @Override
    public void tick() {
        super.tick();

        if (this.level().isClientSide()) {
            return;
        }

        if (this.stuck) {
            if (this.stuckBlockPos == null || this.level().getBlockState(this.stuckBlockPos).isAir()) {
                setStuck(false);
                this.stuckBlockPos = null;
                this.falling = true;
                this.setNoGravity(false);
            } else {
                this.setDeltaMovement(Vec3.ZERO);
                return;
            }
        }

        Entity owner = this.getOwner();
        if (!(owner instanceof Player player) || !player.isAlive()) {
            dropDiscAndDiscard();
            return;
        }

        if (this.falling) {
            this.noPhysics = false;
            this.setNoGravity(false);
            Vec3 vel = this.getDeltaMovement().add(0.0D, -TRIDENT_GRAVITY, 0.0D);
            this.setDeltaMovement(vel);

            HitResult hit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);
            if (hit.getType() == HitResult.Type.BLOCK && hit instanceof BlockHitResult bhr) {
                onHitBlock(bhr);
            } else {
                this.setPos(this.position().add(vel));
            }
            checkEntityHits();
            return;
        }

        int bounceBonusTicks = this.hasReturnUpgrade
                ? this.bounces * RETURN_BOUNCE_GRACE_TICKS
                : this.bounces * 2;

        if (!this.returning && this.tickCount >= this.maxOutwardTicks + bounceBonusTicks) {
            onOutwardComplete();
        }

        if (this.returning) {
            this.setNoGravity(true);
            this.noPhysics = true;
            Vec3 target = player.getEyePosition().subtract(0.0D, 0.25D, 0.0D);
            Vec3 toPlayer = target.subtract(this.position());
            double dist = toPlayer.length();

            if (dist <= 1.35D) {
                returnDiscToPlayer(player);
                return;
            }

            Vec3 desiredVel = toPlayer.normalize().scale(1.2D);
            this.setDeltaMovement(this.getDeltaMovement().lerp(desiredVel, 0.35D));
            this.setPos(this.position().add(this.getDeltaMovement()));
            checkEntityHits();
            return;
        }

        this.setNoGravity(true);
        this.noPhysics = false;
        Vec3 vel = this.getDeltaMovement();
        Vec3 nextPos = this.position().add(vel);
        HitResult blockHit = ProjectileUtil.getHitResultOnMoveVector(this, this::canHitEntity);

        if (blockHit.getType() == HitResult.Type.BLOCK && blockHit instanceof BlockHitResult bhr) {
            onHitBlock(bhr);
        } else {
            this.setPos(nextPos);
        }

        checkEntityHits();
    }

    private void onOutwardComplete() {
        if (this.hasReturnUpgrade) {
            beginReturn();
        } else {
            this.returning = false;
            this.falling = true;
            this.setNoGravity(false);
            this.setDeltaMovement(this.getDeltaMovement().scale(0.35D));
        }
    }

    private void beginReturn() {
        this.returning = true;
        this.falling = false;
        this.hitEntities.clear();
    }

    private void checkEntityHits() {
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }
        List<Entity> candidates = serverLevel.getEntities(this, this.getBoundingBox().inflate(0.35D), this::canHitEntity);
        for (Entity target : candidates) {
            if (target == this.getOwner() || !this.hitEntities.add(target.getUUID())) {
                continue;
            }
            onHitEntity(new EntityHitResult(target));
            if (this.isRemoved()) {
                return;
            }
        }
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        if (this.stuck) {
            return;
        }

        Entity target = result.getEntity();
        if (!(this.level() instanceof ServerLevel serverLevel)) {
            return;
        }

        DamageSource source = this.damageSources().thrown(this, this.getOwner());
        target.hurtServer(serverLevel, source, this.damage);
        if (target instanceof LivingEntity living) {
            Vec3 knock = this.getDeltaMovement().normalize().scale(0.35D);
            living.push(knock.x, 0.1D, knock.z);
        }

        damageDiscDurability(1);
    }

    @Override
    protected void onHitBlock(BlockHitResult result) {
        if (this.returning || this.stuck) {
            return;
        }

        if (this.level() instanceof ServerLevel serverLevel) {
            BlockPos pos = result.getBlockPos();
            BlockState state = serverLevel.getBlockState(pos);

            if (tryBreakFragileBlock(serverLevel, pos, state)) {
                Vec3 step = this.getDeltaMovement().normalize().scale(0.1D);
                this.setPos(result.getLocation().add(step));
                return;
            }

            if (this.getOwner() instanceof Player player) {
                tryTriggerRedstoneBlock(serverLevel, player, pos, state, result);
            }
        }

        if (this.falling) {
            setStuck(true);
            this.stuckBlockPos = result.getBlockPos().immutable();
            this.setDeltaMovement(Vec3.ZERO);
            this.setPos(result.getLocation());
            if (this.level() instanceof ServerLevel serverLevel) {
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.TRIDENT_HIT_GROUND, SoundSource.PLAYERS, 0.8F, 1.0F);
            }
            return;
        }

        Direction normal = result.getDirection();
        Vec3 n = new Vec3(normal.getStepX(), normal.getStepY(), normal.getStepZ());
        Vec3 v = this.getDeltaMovement();
        Vec3 reflected = v.subtract(n.scale(2.0D * v.dot(n))).scale(BOUNCE_DAMPING);

        this.bounces++;
        this.hitEntities.clear();
        this.setPos(result.getLocation().add(n.scale(0.05D)));
        this.setDeltaMovement(reflected);

        if (this.level() instanceof ServerLevel serverLevel) {
            serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 0.7F, 1.4F);
            if (damageDiscDurability(1)) {
                return;
            }
        }

        if (!this.hasReturnUpgrade && this.bounces > this.maxBounces) {
            onOutwardComplete();
        } else if (this.hasReturnUpgrade && this.bounces >= this.maxBounces + RETURN_EXTRA_BOUNCE_CAP) {
            onOutwardComplete();
        }
    }

    private boolean damageDiscDurability(int amount) {
        ItemStack stack = this.getDiscItem();
        if (stack.isEmpty() || !stack.isDamageableItem()) {
            return false;
        }
        if (this.getOwner() instanceof Player player && player.getAbilities().instabuild) {
            return false;
        }

        int nextDamage = stack.getDamageValue() + amount;
        if (nextDamage >= stack.getMaxDamage()) {
            ItemStack brokenCopy = stack.copy();
            this.entityData.set(DATA_STACK, ItemStack.EMPTY);
            if (this.getOwner() instanceof Player player) {
                net.neoforged.neoforge.event.EventHooks.onPlayerDestroyItem(player, brokenCopy, InteractionHand.MAIN_HAND);
            }
            this.discard();
            return true;
        }

        stack.setDamageValue(nextDamage);
        this.entityData.set(DATA_STACK, stack);
        return false;
    }

    private boolean tryBreakFragileBlock(ServerLevel level, BlockPos pos, BlockState state) {
        if (state.is(Blocks.TINTED_GLASS)) {
            int hits = this.tintedGlassHits.merge(pos, 1, Integer::sum);
            if (hits >= 2) {
                this.tintedGlassHits.remove(pos);
                level.destroyBlock(pos, true, this);
                return true;
            }
            level.playSound(null, pos, SoundEvents.GLASS_HIT, SoundSource.BLOCKS, 1.0F, 1.1F);
            return false;
        }

        if (state.is(Tags.Blocks.GLASS_BLOCKS) || state.is(Tags.Blocks.GLASS_PANES)) {
            level.destroyBlock(pos, true, this);
            return true;
        }

        return false;
    }

    private void tryTriggerRedstoneBlock(ServerLevel level, Player player, BlockPos pos, BlockState state, BlockHitResult hit) {
        Block block = state.getBlock();

        if (block instanceof ButtonBlock button) {
            button.press(state, level, pos, player);
            return;
        }

        if (block instanceof LeverBlock lever) {
            lever.pull(state, level, pos, player);
            return;
        }

        if (block instanceof BasePressurePlateBlock && state.hasProperty(BlockStateProperties.POWERED) && !state.getValue(BlockStateProperties.POWERED)) {
            level.setBlock(pos, state.setValue(BlockStateProperties.POWERED, true), 3);
            level.scheduleTick(pos, block, 20);
        }
    }

    @Override
    public void playerTouch(Player player) {
        if (this.level().isClientSide() || !this.stuck) {
            return;
        }
        returnDiscToPlayer(player);
    }

    private void returnDiscToPlayer(Player player) {
        ItemStack stack = this.getDiscItem();
        if (!stack.isEmpty()) {
            if (!player.getAbilities().instabuild && !player.getInventory().add(stack)) {
                player.drop(stack, false);
            }
        }
        this.discard();
    }

    private void dropDiscAndDiscard() {
        ItemStack stack = this.getDiscItem();
        if (!stack.isEmpty() && this.level() instanceof ServerLevel serverLevel) {
            this.spawnAtLocation(serverLevel, stack);
        }
        this.discard();
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);
        output.putInt("Bounces", this.bounces);
        output.putBoolean("Returning", this.returning);
        output.putBoolean("HasReturnUpgrade", this.hasReturnUpgrade);
        output.putBoolean("Falling", this.falling);
        output.putBoolean("Stuck", this.stuck);
        if (!this.getDiscItem().isEmpty()) {
            output.store("DiscItem", ItemStack.CODEC, this.getDiscItem());
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);
        this.bounces = input.getIntOr("Bounces", 0);
        this.returning = input.getBooleanOr("Returning", false);
        this.hasReturnUpgrade = input.getBooleanOr("HasReturnUpgrade", false);
        this.falling = input.getBooleanOr("Falling", false);
        setStuck(input.getBooleanOr("Stuck", false));
        this.entityData.set(DATA_STACK, input.read("DiscItem", ItemStack.CODEC).orElse(ItemStack.EMPTY));
    }
}
