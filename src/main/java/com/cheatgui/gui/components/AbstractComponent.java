package com.cheatgui.gui.components;

import net.minecraft.client.gui.GuiGraphics;

public abstract class AbstractComponent {
    protected int x;
    protected int y;
    protected int width;
    protected int height;
    protected String label;

    public AbstractComponent(int x, int y, int width, String label) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = 15;
        this.label = label;
    }

    public abstract void render(GuiGraphics guiGraphics, int mouseX, int mouseY);

    public abstract void onClick();

    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}