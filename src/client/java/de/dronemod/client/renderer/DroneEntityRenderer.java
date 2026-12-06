
package de.dronemod.client.renderer;

import com.mojang.math.Axis;
import de.dronemod.client.model.DroneModel;
import de.dronemod.client.state.DroneRenderState;
import de.dronemod.entity.DroneEntity;

import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import com.mojang.blaze3d.vertex.PoseStack;
import com.geckolib.renderer.base.RenderPassInfo;
import net.minecraft.util.Mth;

public class DroneEntityRenderer extends GeoEntityRenderer<DroneEntity, DroneRenderState> {

    public DroneEntityRenderer(EntityRendererProvider.Context context) {
        super(context, new DroneModel());
        this.withScale(1.0f, 1.0f);
    }

    @Override
    public DroneRenderState createRenderState(
            DroneEntity entity,
            Void relatedObject
    ) {
        return new DroneRenderState();
    }

    @Override
    public void addRenderData(
            DroneEntity animatable,
            Void relatedObject,
            DroneRenderState renderState,
            float partialTick
    ) {
        renderState.addGeckolibData(
                DroneModel.GREEN_LIGHT_ON,
                animatable.tickCount % 20 < 10
        );

        renderState.droneDamage = animatable.getDamage();
        renderState.droneHurtTime = animatable.getHurtTime();
        renderState.droneHurtDir = animatable.getDroneHurtDir();
    }

    @Override
    protected void applyRotations(
            RenderPassInfo<DroneRenderState> renderPassInfo,
            PoseStack poseStack,
            float nativeScale
    ) {
        super.applyRotations(renderPassInfo, poseStack, nativeScale);

        DroneRenderState state = renderPassInfo.renderState();

        float hurtTime = state.droneHurtTime;
        float damage = state.droneDamage;

        if (hurtTime > 0.0F) {
            float wobble = state.droneHurtDir
                    * Mth.sin(hurtTime)
                    * hurtTime
                    * damage / 10.0F;

            poseStack.rotateDegrees(Axis.XP, wobble);
        }
    }
}
