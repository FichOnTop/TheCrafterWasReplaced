package de.dronemod.entity;

import com.geckolib.animation.object.PlayState;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.Level;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.util.GeckoLibUtil;
import com.geckolib.animatable.manager.AnimatableManager.ControllerRegistrar;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;

public class DroneEntity extends Mob implements GeoEntity {

    private final AnimatableInstanceCache geoCache =
            GeckoLibUtil.createInstanceCache(this);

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

        BlockPos targetPos = BlockPos.containing(
                getX(), getY(), getZ()
        ).relative(direction);

        if (!level().getBlockState(targetPos).isAir()) {
            return;
        }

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

        if (direction.getAxis() != Direction.Axis.Y) {
            triggerAnim("flight", "flight_forward");
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    public boolean isPushedByFluid() {
        return false;
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        //permanent rotating animation
        controllers.add(
                new AnimationController<>("propeller", state ->
                        state.setAndContinue(
                                RawAnimation.begin().thenLoop("propeller_spin")
                        )
                )
        );

        //flight animation
        controllers.add(
                new AnimationController<>("flight", state -> PlayState.STOP)
                        .triggerableAnim(
                                "flight_forward",
                                RawAnimation.begin().thenPlay("flight_forward")
                        )
        );
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return geoCache;
    }
}