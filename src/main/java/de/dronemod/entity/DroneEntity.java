package de.dronemod.entity;

import com.geckolib.animation.object.PlayState;
import de.dronemod.inventory.DroneMenu;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.AABB;
import net.minecraft.core.BlockPos;
import com.geckolib.animatable.GeoEntity;
import com.geckolib.animatable.instance.AnimatableInstanceCache;
import com.geckolib.animatable.manager.AnimatableManager;
import com.geckolib.util.GeckoLibUtil;
import com.geckolib.animation.AnimationController;
import com.geckolib.animation.RawAnimation;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.Container;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.menu.v1.ExtendedMenuProvider;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.Containers;


public class DroneEntity extends Mob implements GeoEntity {

    private final AnimatableInstanceCache geoCache =
            GeckoLibUtil.createInstanceCache(this);

    private final SimpleContainer inventory = new SimpleContainer(9);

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

    public Container getInventory() {
        return inventory;
    }

    @Override
    protected void addAdditionalSaveData(ValueOutput output) {
        super.addAdditionalSaveData(output);

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            output.store(
                    "Slot" + i,
                    ItemStack.CODEC,
                    inventory.getItem(i)
            );
        }
    }

    @Override
    protected void readAdditionalSaveData(ValueInput input) {
        super.readAdditionalSaveData(input);

        for (int i = 0; i < inventory.getContainerSize(); i++) {
            ItemStack stack = input.read(
                    "Slot" + i,
                    ItemStack.CODEC
            ).orElse(ItemStack.EMPTY);

            inventory.setItem(i, stack);
        }
    }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!level().isClientSide() && player instanceof ServerPlayer serverPlayer) {
            serverPlayer.openMenu(new ExtendedMenuProvider<Integer>() {

                @Override
                public Component getDisplayName() {
                    return Component.literal("Drone");
                }

                @Override
                public Integer getScreenOpeningData(ServerPlayer player) {
                    return DroneEntity.this.getId();
                }

                @Override
                public DroneMenu createMenu(
                        int containerId,
                        Inventory inventory,
                        Player player
                ) {
                    return new DroneMenu(
                            containerId,
                            inventory,
                            DroneEntity.this.getId()
                    );
                }
            });
        }

        return InteractionResult.SUCCESS;
    }

    @Override
    protected void dropAllDeathLoot(ServerLevel level, DamageSource source) {
        super.dropAllDeathLoot(level, source);

        Containers.dropContents(level, this, inventory);
    }

}