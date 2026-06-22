package com.cheatgui.gui.components;

import net.minecraft.client.gui.GuiGraphics;

public class ToggleComponent extends AbstractComponent {
    private boolean enabled = false;

    public ToggleComponent(int x, int y, int width, String label, boolean enabled) {
        super(x, y, width, label);
        this.enabled = enabled;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        // Background
        int bgColor = isMouseOver(mouseX, mouseY) ? 0xFF1a1a1a : 0xFF0f0f0f;
        guiGraphics.fill(x, y, x + width, y + height, bgColor);

        // Border
        int borderColor = isMouseOver(mouseX, mouseY) ? 0xFF00FF00 : 0xFF1a1a1a;
        guiGraphics.fill(x, y, x + width, y + 1, borderColor);
        guiGraphics.fill(x, y + height - 1, x + width, y + height, borderColor);
        guiGraphics.fill(x, y, x + 1, y + height, borderColor);
        guiGraphics.fill(x + width - 1, y, x + width, y + height, borderColor);

        // Toggle box
        int toggleSize = 11;
        int toggleX = x + width - toggleSize - 3;
        int toggleY = y + 2;

        int toggleBgColor = 0xFF0a0a0a;
        guiGraphics.fill(toggleX, toggleY, toggleX + toggleSize, toggleY + toggleSize, toggleBgColor);

        int toggleColor = enabled ? 0xFF00FF00 : 0xFF555555;
        guiGraphics.fill(toggleX + 1, toggleY + 1, toggleX + toggleSize - 1, toggleY + toggleSize - 1, toggleColor);

        // Label
        int textColor = enabled ? 0xFF00FF00 : 0xFFAAAAAA;
        guiGraphics.drawString(null, label, x + 3, y + 3, textColor, false);
    }

    @Override
    public void onClick() {
        enabled = !enabled;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}