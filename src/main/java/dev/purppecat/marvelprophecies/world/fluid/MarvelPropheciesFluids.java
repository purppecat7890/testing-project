package dev.purppecat.marvelprophecies.world.fluid;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class MarvelPropheciesFluids {
    public static final DeferredRegister<Fluid> FLUIDS = DeferredRegister.create(Registries.FLUID, MarvelProphecies.MODID);

    public static final DeferredHolder<Fluid, BaseFlowingFluid.Source> SUPER_SOLDIER_SERUM = FLUIDS.register("super_soldier_serum", () -> new BaseFlowingFluid.Source(serumProperties()));
    public static final DeferredHolder<Fluid, BaseFlowingFluid.Flowing> FLOWING_SUPER_SOLDIER_SERUM = FLUIDS.register("flowing_super_soldier_serum", () -> new BaseFlowingFluid.Flowing(serumProperties()));

    private MarvelPropheciesFluids() {}

    private static BaseFlowingFluid.Properties serumProperties() {
        return new BaseFlowingFluid.Properties(
                MarvelPropheciesFluidTypes.SUPER_SOLDIER_SERUM,
                SUPER_SOLDIER_SERUM,
                FLOWING_SUPER_SOLDIER_SERUM).slopeFindDistance(3).levelDecreasePerBlock(1).tickRate(5);
    }

    public static void register(IEventBus modEventBus) {
        FLUIDS.register(modEventBus);
    }
}
