package com.cheatgui.gui.components;

import net.minecraft.client.gui.GuiGraphics;

public class ButtonComponent extends AbstractComponent {
    private Runnable onClickCallback;
    private boolean clicked = false;

    public ButtonComponent(int x, int y, int width, String label, Runnable onClickCallback) {
        super(x, y, width, label);
        this.onClickCallback = onClickCallback;
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        boolean hovered = isMouseOver(mouseX, mouseY);
        
        // Background
        int bgColor = hovered ? 0xFF1a1a1a : 0xFF0f0f0f;
        if (clicked) bgColor = 0xFF00FF00;
        guiGraphics.fill(x, y, x + width, y + height, bgColor);

        // Border
        int borderColor = hovered ? 0xFF00FF00 : 0xFF1a1a1a;
        guiGraphics.fill(x, y, x + width, y + 1, borderColor);
        guiGraphics.fill(x, y + height - 1, x + width, y + height, borderColor);
        guiGraphics.fill(x, y, x + 1, y + height, borderColor);
        guiGraphics.fill(x + width - 1, y, x + width, y + height, borderColor);

        // Label
        int textColor = hovered || clicked ? 0xFF000000 : 0xFFAAAAAA;
        if (!hovered && !clicked) textColor = 0xFFAAAAAA;
        guiGraphics.drawCenteredString(null, label, x + width / 2, y + 3, textColor, false);
    }

    @Override
    public void onClick() {
        clicked = true;
        if (onClickCallback != null) {
            onClickCallback.run();
        }
    }
}