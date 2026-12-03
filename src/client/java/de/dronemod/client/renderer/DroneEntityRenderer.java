package de.dronemod.client.renderer;

import de.dronemod.TheCrafterWasReplaced;
import de.dronemod.client.model.DroneModel;
import de.dronemod.client.model.DroneModelLayers;
import de.dronemod.client.state.DroneRenderState;
import de.dronemod.entity.DroneEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class DroneEntityRenderer extends MobRenderer<DroneEntity, DroneRenderState, DroneModel> {

    private static final Identifier TEXTURE =
            TheCrafterWasReplaced.id("textures/entity/drone.png");

    public DroneEntityRenderer(EntityRendererProvider.Context context) {
        super(
                context,
                new DroneModel(context.bakeLayer(DroneModelLayers.DRONE)),
                0.3f
        );
    }

    @Override
    public DroneRenderState createRenderState() {
        return new DroneRenderState();
    }

    @Override
    public Identifier getTextureLocation(DroneRenderState state) {
        return TEXTURE;
    }
}