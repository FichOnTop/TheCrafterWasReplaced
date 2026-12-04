package de.dronemod.client.renderer;

import de.dronemod.TheCrafterWasReplaced;
import de.dronemod.client.model.DroneModelOld;
import de.dronemod.client.model.DroneModelLayers;
import de.dronemod.client.state.DroneRenderState;
import de.dronemod.entity.DroneEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class DroneEntityRendererOld extends MobRenderer<DroneEntity, DroneRenderState, DroneModelOld> {

    private static final Identifier TEXTURE =
            TheCrafterWasReplaced.id("textures/entity/drone.png");

    public DroneEntityRendererOld(EntityRendererProvider.Context context) {
        super(
                context,
                new DroneModelOld(context.bakeLayer(DroneModelLayers.DRONE)),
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