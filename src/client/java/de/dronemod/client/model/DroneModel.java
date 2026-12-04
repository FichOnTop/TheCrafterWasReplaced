package de.dronemod.client.model;

import com.geckolib.model.GeoModel;
import com.geckolib.renderer.base.GeoRenderState;
import de.dronemod.TheCrafterWasReplaced;
import de.dronemod.entity.DroneEntity;
import net.minecraft.resources.Identifier;
import com.geckolib.constant.dataticket.DataTicket;

public class DroneModel extends GeoModel<DroneEntity> {

    public static final DataTicket<Boolean> GREEN_LIGHT_ON =
            DataTicket.create("green_light_on", Boolean.class);

    @Override
    public Identifier getModelResource(GeoRenderState renderState) {
        return TheCrafterWasReplaced.id("entity/drone");
    }

    @Override
    public Identifier getTextureResource(GeoRenderState renderState) {
        boolean lightOn = renderState.getOrDefaultGeckolibData(
                GREEN_LIGHT_ON, false
        );

        return TheCrafterWasReplaced.id(
                lightOn
                        ? "textures/entity/drone_on.png"
                        : "textures/entity/drone.png"
        );
    }

    @Override
    public Identifier getAnimationResource(DroneEntity animatable) {
        return TheCrafterWasReplaced.id("entity/drone");
    }
}