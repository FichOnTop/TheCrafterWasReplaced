package de.dronemod;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import de.dronemod.entity.DroneEntity;
import de.dronemod.entity.ModEntityTypes;
import net.minecraft.world.entity.EntitySpawnReason;

public class DroneCommands {

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("drone")
                            .executes(context -> {
                                var source = context.getSource();

                                DroneEntity drone = ModEntityTypes.DRONE.create(
                                        source.getLevel(),
                                        EntitySpawnReason.COMMAND
                                );

                                if (drone == null) {
                                    return 0;
                                }

                                drone.setPos(source.getPosition());
                                source.getLevel().addFreshEntity(drone);

                                source.sendSuccess(
                                        () -> Component.literal("Drone spawned!"),
                                        false
                                );

                                return 1;
                            })
            );
        });
    }

}
