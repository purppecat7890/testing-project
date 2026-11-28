package dev.purppecat.marvelprophecies.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import dev.purppecat.marvelprophecies.world.entity.ThrowingDiscEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.ItemDisplayContext;

public class ThrowingDiscRenderer extends EntityRenderer<ThrowingDiscEntity, ThrowingDiscRenderer.DiscRenderState> {
    private final ItemModelResolver itemModelResolver;

    public ThrowingDiscRenderer(EntityRendererProvider.Context context) {
        super(context);
        this.itemModelResolver = context.getItemModelResolver();
    }

    @Override
    public DiscRenderState createRenderState() {
        return new DiscRenderState();
    }

    @Override
    public void extractRenderState(ThrowingDiscEntity entity, DiscRenderState state, float partialTick) {
        super.extractRenderState(entity, state, partialTick);
        if (!entity.isStuck()) {
            state.spinAngle = (entity.tickCount + partialTick) * 36.0F;
        }
        state.itemState = new ItemStackRenderState();
        this.itemModelResolver.updateForTopItem(
                state.itemState,
                entity.getDiscItem(),
                ItemDisplayContext.FIXED,
                entity.level(),
                null,
                entity.getId());
    }

    @Override
    public void submit(DiscRenderState state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState cameraState) {
        poseStack.pushPose();
        poseStack.scale(1.4F, 1.4F, 1.4F);
        poseStack.mulPose(Axis.YP.rotationDegrees(state.spinAngle));
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        state.itemState.submit(poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY, state.outlineColor);
        poseStack.popPose();
        super.submit(state, poseStack, collector, cameraState);
    }

    public static final class DiscRenderState extends EntityRenderState {
        public float spinAngle;
        public ItemStackRenderState itemState;
    }
}
