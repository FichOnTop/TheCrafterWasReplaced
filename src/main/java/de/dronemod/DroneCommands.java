package de.dronemod;

import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class DroneCommands {

    public static void register() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(
                    Commands.literal("drone")
                            .executes(context -> {
                                context.getSource().sendSuccess(
                                        () -> Component.literal("Drone mod initialized!"),
                                        false
                                );
                                return 1;
                            })
            );
        });
    }

}
