package dev.purppecat.marvelprophecies.world.fluid;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import net.minecraft.sounds.SoundEvents;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.joml.Vector4f;

public final class MarvelPropheciesFluidTypes {
    public static final DeferredRegister<FluidType> FLUID_TYPES = DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, MarvelProphecies.MODID);

    public static final int SERUM_COLOR = 0xFF77B3A7;
    public static final Vector4f SERUM_FOG_COLOR = new Vector4f(0.467F, 0.702F, 0.655F, 1.0F);

    public static final DeferredHolder<FluidType, SuperSoldierSerumFluidType> SUPER_SOLDIER_SERUM = FLUID_TYPES.register("super_soldier_serum", () -> new SuperSoldierSerumFluidType(
            SERUM_COLOR,
            SERUM_FOG_COLOR,
            properties()));

    private MarvelPropheciesFluidTypes() {}

    private static FluidType.Properties properties() {
        return FluidType.Properties.create()
                .descriptionId("fluid.marvelprophecies.super_soldier_serum")
                .lightLevel(15)
                .fallDistanceModifier(0.0F)
                .canExtinguish(true)
                .canConvertToSource(false)
                .supportsBoating(false)
                .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
                .sound(SoundActions.FLUID_VAPORIZE, SoundEvents.FIRE_EXTINGUISH);
    }

    public static void register(IEventBus modEventBus) {
        FLUID_TYPES.register(modEventBus);
    }
}
