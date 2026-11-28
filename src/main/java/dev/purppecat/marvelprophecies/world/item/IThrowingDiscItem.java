package dev.purppecat.marvelprophecies.world.item;

import dev.purppecat.marvelprophecies.world.entity.ThrowingDiscEntity;
import dev.purppecat.marvelprophecies.world.item.upgrade.MarvelPropheciesItemUpgrades;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUseAnimation;
import net.minecraft.world.level.Level;
import net.threetag.palladium.item.upgrade.ItemUpgrades;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public abstract class IThrowingDiscItem extends Item {
    public static final int MAX_USE_DURATION = 72000;
    public static final int THROW_THRESHOLD_TICKS = 6;
    public static final int THROW_COOLDOWN_TICKS = 20;

    public IThrowingDiscItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public float getAttackDamageBonus(Entity victim, float damage, DamageSource damageSource) {
        return super.getAttackDamageBonus(victim, 4, damageSource);
    }

    @Override
    public int getUseDuration(ItemStack stack, LivingEntity entity) {
        return MAX_USE_DURATION;
    }

    @Override
    public ItemUseAnimation getUseAnimation(ItemStack stack) {
        return ItemUseAnimation.BLOCK;
    }

    protected void spawnThrowingDisc(Level level, Player player, ItemStack stack, float damage, int maxOutwardTicks, int maxBounces, boolean recallWithoutUpgrade) {
        if (level.isClientSide()) {
            return;
        }

        ItemStack discStack = stack.copyWithCount(1);
        boolean hasMagneticRecall = level.registryAccess()
                .lookup(PalladiumRegistryKeys.ITEM_UPGRADE)
                .flatMap(lookup -> lookup.get(MarvelPropheciesItemUpgrades.MAGNETIC_RECALL))
                .map(holder -> ItemUpgrades.get(discStack).has(holder))
                .orElse(false);

        ThrowingDiscEntity disc = new ThrowingDiscEntity(level, player, discStack, damage, maxOutwardTicks, maxBounces);
        disc.setHasReturnUpgrade(hasMagneticRecall || recallWithoutUpgrade);
        disc.shootFromRotation(player, player.getXRot(), player.getYRot(), 0.0F, 1.5F, 1.0F);
        level.addFreshEntity(disc);

        if (!player.getAbilities().instabuild) {
            stack.shrink(1);
        }

        level.playSound(null, player.getX(), player.getY(), player.getZ(), SoundEvents.TRIDENT_THROW, SoundSource.PLAYERS, 0.8F, 1.0F);
    }
}
