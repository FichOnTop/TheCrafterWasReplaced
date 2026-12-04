package de.dronemod.registry;

import de.dronemod.inventory.DroneMenu;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.flag.FeatureFlags;

public class ModMenuTypes {

    public static final ResourceKey<MenuType<?>> DRONE_MENU_KEY =
            ResourceKey.create(
                    Registries.MENU,
                    Identifier.fromNamespaceAndPath("drone-mod", "drone")
            );

    public static final MenuType<DroneMenu> DRONE_MENU =
            Registry.register(
                    BuiltInRegistries.MENU,
                    DRONE_MENU_KEY,
                    new ExtendedMenuType<>(
                            (containerId, inventory, entityId) ->
                                    new DroneMenu(containerId, inventory, entityId),
                            ByteBufCodecs.VAR_INT
                    )
            );

    public static void initialize() {
    }
}