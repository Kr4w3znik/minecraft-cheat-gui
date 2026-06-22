package com.cheatgui.gui;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import com.cheatgui.gui.panel.Panel;
import org.lwjgl.glfw.GLFW;

public class ClickGuiScreen extends Screen {
    private Panel panel;
    private double dragX = 0;
    private double dragY = 0;
    private boolean dragging = false;

    public ClickGuiScreen() {
        super(Component.literal("Cheat GUI"));
        this.panel = new Panel(50, 50, 250, 350, "\u00a7a[GUI]");
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // Transparent background
        guiGraphics.fill(0, 0, this.width, this.height, 0x00000000);

        // Render panel
        panel.render(guiGraphics, mouseX, mouseY);

        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
        return panel.mouseScrolled(mouseX, mouseY, verticalAmount);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            if (panel.isMouseOverHeader(mouseX, mouseY)) {
                dragging = true;
                dragX = mouseX - panel.getX();
                dragY = mouseY - panel.getY();
                return true;
            }
            return panel.mouseClicked(mouseX, mouseY, button);
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (button == 0) {
            dragging = false;
        }
        return panel.mouseReleased(mouseX, mouseY, button) || super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double dragX, double dragY) {
        if (dragging && button == 0) {
            panel.setPosition((int) (mouseX - this.dragX), (int) (mouseY - this.dragY));
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, dragX, dragY);
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == GLFW.GLFW_KEY_ESCAPE || keyCode == GLFW.GLFW_KEY_INSERT) {
            this.minecraft.setScreen(null);
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}