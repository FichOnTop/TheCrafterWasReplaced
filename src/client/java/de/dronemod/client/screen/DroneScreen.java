
package de.dronemod.client.screen;

import de.dronemod.inventory.DroneMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

public class DroneScreen extends AbstractContainerScreen<DroneMenu> {

    public DroneScreen(
            DroneMenu menu,
            Inventory playerInventory,
            Component title
    ) {
        super(menu, playerInventory, title);
    }

    @Override
    public void extractBackground(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float partialTick
    ) {
        int x = this.leftPos;
        int y = this.topPos;

        // Main background
        graphics.fill(
                x, y,
                x + this.imageWidth,
                y + this.imageHeight,
                0xFFC6C6C6
        );

        // Border
        graphics.fill(x, y, x + this.imageWidth, y + 2, 0xFF555555);
        graphics.fill(x, y, x + 2, y + this.imageHeight, 0xFF555555);
        graphics.fill(x + this.imageWidth - 2, y, x + this.imageWidth, y + this.imageHeight, 0xFF555555);
        graphics.fill(x, y + this.imageHeight - 2, x + this.imageWidth, y + this.imageHeight, 0xFF555555);
        drawSlotBackgrounds(graphics);
    }

    private void drawSlotBackgrounds(GuiGraphicsExtractor graphics) {
        // Drone inventory: 3x3
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                drawSlotBackground(
                        graphics,
                        this.leftPos + 62 + col * 18,
                        this.topPos + 17 + row * 18
                );
            }
        }

        // Player inventory: 3x3
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 9; col++) {
                drawSlotBackground(
                        graphics,
                        this.leftPos + 8 + col * 18,
                        this.topPos + 84 + row * 18
                );
            }
        }

        // Hotbar
        for (int col = 0; col < 9; col++) {
            drawSlotBackground(
                    graphics,
                    this.leftPos + 8 + col * 18,
                    this.topPos + 142
            );
        }
    }

    private void drawSlotBackground(
            GuiGraphicsExtractor graphics,
            int x,
            int y
    ) {
        // Dark border
        graphics.fill(
                x, y,
                x + 16, y + 16,
                0xFF373737
        );

        // Slot surface
        graphics.fill(
                x + 1, y + 1,
                x + 15, y + 15,
                0xFF8B8B8B
        );
    }
}
