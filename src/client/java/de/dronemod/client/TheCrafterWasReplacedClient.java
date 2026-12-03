package de.dronemod.client;

import net.fabricmc.api.ClientModInitializer;

import de.dronemod.client.model.DroneModelRegistration;
import de.dronemod.client.model.DroneModelRegistration;
import de.dronemod.client.renderer.DroneEntityRenderer;
import de.dronemod.entity.ModEntityTypes;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheCrafterWasReplacedClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		// This entrypoint is suitable for setting up client-specific logic, such as rendering.
		DroneModelRegistration.register();

		EntityRenderers.register(
				ModEntityTypes.DRONE,
				DroneEntityRenderer::new
		);
	}
}