package de.dronemod.client.model;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import de.dronemod.TheCrafterWasReplaced;
import de.dronemod.entity.DroneEntity;
import net.minecraft.resources.Identifier;

public class DroneModel extends GeoModel<DroneEntity> {

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return TheCrafterWasReplaced.id("entity/drone");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        return TheCrafterWasReplaced.id(
                "textures/entity/drone.png"
        );
    }

    @Override
    public Identifier getAnimationResource(DroneEntity animatable) {
        return TheCrafterWasReplaced.id("entity/drone");
    }
}