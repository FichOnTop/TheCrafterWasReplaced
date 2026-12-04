
package de.dronemod.client.renderer;

import com.mojang.math.Axis;
import de.dronemod.client.model.DroneModel;
import de.dronemod.client.state.DroneRenderState;
import de.dronemod.entity.DroneEntity;

import com.geckolib.renderer.GeoEntityRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;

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
    }
}
