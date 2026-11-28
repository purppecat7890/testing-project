package dev.purppecat.marvelprophecies.client;

import dev.purppecat.marvelprophecies.client.renderer.ThrowingDiscRenderer;
import dev.purppecat.marvelprophecies.world.entity.MarvelPropheciesEntityTypes;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluidTypes;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluids;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterFluidModelsEvent;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import org.joml.Vector4f;

public class MarvelPropheciesClientEvents {
    public static void onRegisterFluidModels(RegisterFluidModelsEvent event) {
        event.register(
                new FluidModel.Unbaked(
                        new Material(Identifier.withDefaultNamespace("block/water_still")),
                        new Material(Identifier.withDefaultNamespace("block/water_flow")),
                        null,
                        state -> MarvelPropheciesFluidTypes.SERUM_COLOR),
                MarvelPropheciesFluids.SUPER_SOLDIER_SERUM,
                MarvelPropheciesFluids.FLOWING_SUPER_SOLDIER_SERUM);
    }

    public static void onRegisterClientExtensions(RegisterClientExtensionsEvent event) {
        event.registerFluidType(new IClientFluidTypeExtensions() {
            @Override
            public void modifyFogColor(Camera camera, float partialTick, ClientLevel level, int renderDistance, float darkenWorldAmount, Vector4f fluidFogColor) {
                Vector4f fog = MarvelPropheciesFluidTypes.SERUM_FOG_COLOR;
                fluidFogColor.set(fog.x(), fog.y(), fog.z(), fog.w());
            }
        }, MarvelPropheciesFluidTypes.SUPER_SOLDIER_SERUM.get());
    }

    public static void onRegisterRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(MarvelPropheciesEntityTypes.THROWING_DISC.get(), ThrowingDiscRenderer::new);
    }
}
