
package de.dronemod.client;

import de.dronemod.client.renderer.DroneEntityRenderer;
import de.dronemod.client.screen.DroneScreen;
import de.dronemod.entity.ModEntityTypes;
import de.dronemod.registry.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class TheCrafterWasReplacedClient implements ClientModInitializer {

	@Override
	public void onInitializeClient() {
		EntityRenderers.register(
				ModEntityTypes.DRONE,
				DroneEntityRenderer::new
		);
		MenuScreens.register(
				ModMenuTypes.DRONE_MENU,
				DroneScreen::new
		);
	}
}
