package de.dronemod.entity;

import de.dronemod.TheCrafterWasReplaced;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;

public class ModEntityTypeIds {

    public static final ResourceKey<EntityType<?>> DRONE = create("drone");

    private static ResourceKey<EntityType<?>> create(String name) {
        return ResourceKey.create(
                Registries.ENTITY_TYPE,
                TheCrafterWasReplaced.id(name)
        );
    }
}