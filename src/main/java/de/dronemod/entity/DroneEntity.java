package de.dronemod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;

public class DroneEntity extends Mob {

    public DroneEntity(EntityType<? extends DroneEntity> entityType, Level level) {
        super(entityType, level);

        setNoGravity(true);
    }
}