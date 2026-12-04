package de.dronemod.entity;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.core.Direction;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;

public class DroneEntity extends Mob {

    public DroneEntity(EntityType<? extends DroneEntity> entityType, Level level) {
        super(entityType, level);

        setNoGravity(true);
    }

    public void moveOneBlock(Direction direction) {
        Vec3 movement = new Vec3(
                direction.getStepX(),
                direction.getStepY(),
                direction.getStepZ()
        );

        AABB targetBox = getBoundingBox().move(movement);

        if (!level().noCollision(this, targetBox)) {
            return;
        }

        if (direction.getAxis() != Direction.Axis.Y) {
            setYRot(direction.toYRot());
            setYHeadRot(direction.toYRot());
            setYBodyRot(direction.toYRot());
        }

        setPos(
                getX() + movement.x,
                getY() + movement.y,
                getZ() + movement.z
        );
    }

    @Override
    public boolean isPushable() {
        return false;
    }
}