package de.dronemod.client.model;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;

public class DroneModelRegistration {

    public static void register() {
        ModelLayerRegistry.registerModelLayer(
                DroneModelLayers.DRONE,
                DroneModelOld::getTexturedModelData
        );
    }
}