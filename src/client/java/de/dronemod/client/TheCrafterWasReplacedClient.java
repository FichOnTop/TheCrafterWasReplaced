
package de.dronemod.client;

import de.dronemod.client.renderer.DroneEntityRenderer;
import de.dronemod.entity.ModEntityTypes;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheCrafterWasReplacedClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		EntityRenderers.register(
				ModEntityTypes.DRONE,
				DroneEntityRenderer::new
		);
	}
}
