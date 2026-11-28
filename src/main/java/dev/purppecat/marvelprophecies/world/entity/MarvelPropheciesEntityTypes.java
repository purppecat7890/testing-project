package dev.purppecat.marvelprophecies.world.entity;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MarvelPropheciesEntityTypes {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(Registries.ENTITY_TYPE, MarvelProphecies.MODID);

    public static final Supplier<EntityType<ThrowingDiscEntity>> THROWING_DISC = ENTITY_TYPES.register("throwing_disc", () -> EntityType.Builder.<ThrowingDiscEntity>of(
            ThrowingDiscEntity::new,
            MobCategory.MISC)
            .sized(0.5F, 0.15F)
            .clientTrackingRange(8)
            .updateInterval(1)
            .build(ResourceKey.create(Registries.ENTITY_TYPE, Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, "throwing_disc"))));

    public static void register(IEventBus modEventBus) {
        ENTITY_TYPES.register(modEventBus);
    }
}
