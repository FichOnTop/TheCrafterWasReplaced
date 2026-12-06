package de.dronemod.item;

import de.dronemod.TheCrafterWasReplaced;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;

public class ModItemIds {

    public static final ResourceKey<Item> DRONE = create("drone");

    private static ResourceKey<Item> create(String name) {
        return ResourceKey.create(
                Registries.ITEM,
                TheCrafterWasReplaced.id(name)
        );
    }
}