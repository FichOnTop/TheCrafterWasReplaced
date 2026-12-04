package de.dronemod.entity;

import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.attributes.Attributes;

public class ModEntityTypes {

    public static final EntityType<DroneEntity> DRONE = register(
            ModEntityTypeIds.DRONE,
            EntityType.Builder.<DroneEntity>of(DroneEntity::new, MobCategory.MISC)
                    .sized(1.0f, 1.0f),
            Mob.createMobAttributes()
                    .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
    );

    private static <T extends Entity> EntityType<T> register(
            ResourceKey<EntityType<?>> key,
            EntityType.Builder<T> builder
    ) {
        return Registry.register(
                BuiltInRegistries.ENTITY_TYPE,
                key,
                builder.build(key)
        );
    }

    private static <T extends LivingEntity> EntityType<T> register(
            ResourceKey<EntityType<?>> key,
            EntityType.Builder<T> builder,
            net.minecraft.world.entity.ai.attributes.AttributeSupplier.Builder attributes
    ) {
        EntityType<T> type = register(key, builder);
        FabricDefaultAttributeRegistry.register(type, attributes);
        return type;
    }

    public static void initialize() {
    }
}