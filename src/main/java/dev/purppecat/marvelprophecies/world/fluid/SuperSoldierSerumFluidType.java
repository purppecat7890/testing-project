package dev.purppecat.marvelprophecies.world.fluid;

import net.neoforged.neoforge.fluids.FluidType;
import org.joml.Vector4f;

public class SuperSoldierSerumFluidType extends FluidType {
    private final int tintColor;
    private final Vector4f fogColor;

    public SuperSoldierSerumFluidType(int tintColor, Vector4f fogColor, FluidType.Properties properties) {
        super(properties);
        this.tintColor = tintColor;
        this.fogColor = fogColor;
    }

    public int getTintColor() {
        return this.tintColor;
    }

    public Vector4f getFogColor() {
        return this.fogColor;
    }
}
