package de.dronemod.item;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;

public class ModItems {

    public static final Item DRONE = Registry.register(
            BuiltInRegistries.ITEM,
            ModItemIds.DRONE,
            new DroneItem(new Item.Properties().setId(ModItemIds.DRONE))
    );

    public static void initialize() {
    }
}