package de.dronemod.item;

import de.dronemod.entity.DroneEntity;
import de.dronemod.entity.ModEntityTypes;
import de.dronemod.DroneCommands;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;

public class DroneItem extends Item {

    public DroneItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        if (context.getLevel().isClientSide()) {
            return InteractionResult.SUCCESS;
        }

        BlockPos spawnPos = context.getClickedPos().relative(
                context.getClickedFace()
        );

        DroneEntity drone = ModEntityTypes.DRONE.create(
                context.getLevel(),
                EntitySpawnReason.SPAWN_ITEM_USE
        );

        if (drone == null) {
            return InteractionResult.FAIL;
        }

        drone.setPos(
                spawnPos.getX() + 0.5,
                spawnPos.getY(),
                spawnPos.getZ() + 0.5
        );

        if (context.getPlayer() != null) {
            float playerYaw = context.getPlayer().getYRot();

            drone.setYRot(playerYaw);
            drone.setYBodyRot(playerYaw);
            drone.setYHeadRot(playerYaw);
        }

        if (!context.getLevel().addFreshEntity(drone)) {
            return InteractionResult.FAIL;
        }

        context.getItemInHand().shrink(1);

        DroneCommands.setLastSpawnedDrone(drone);

        return InteractionResult.SUCCESS;
    }
}