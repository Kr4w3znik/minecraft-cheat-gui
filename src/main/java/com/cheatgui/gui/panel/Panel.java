package com.cheatgui.gui.panel;

import net.minecraft.client.gui.GuiGraphics;
import java.util.ArrayList;
import java.util.List;
import com.cheatgui.gui.components.AbstractComponent;
import com.cheatgui.gui.components.ToggleComponent;
import com.cheatgui.gui.components.ButtonComponent;

public class Panel {
    private int x;
    private int y;
    private int width;
    private int height;
    private String title;
    private List<AbstractComponent> components;
    private int scrollOffset = 0;
    private final int headerHeight = 22;

    public Panel(int x, int y, int width, int height, String title) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.title = title;
        this.components = new ArrayList<>();

        // Add example components
        this.components.add(new ToggleComponent(5, 30, width - 10, "Test Mode 1", false));
        this.components.add(new ToggleComponent(5, 50, width - 10, "Test Mode 2", false));
        this.components.add(new ToggleComponent(5, 70, width - 10, "Test Mode 3", false));
        this.components.add(new ToggleComponent(5, 90, width - 10, "Test Mode 4", false));
        this.components.add(new ButtonComponent(5, 110, (width - 15) / 2, "Button 1", () -> {}));
        this.components.add(new ButtonComponent((width / 2) + 5, 110, (width - 15) / 2, "Button 2", () -> {}));
        this.components.add(new ToggleComponent(5, 130, width - 10, "Test Mode 5", false));
        this.components.add(new ToggleComponent(5, 150, width - 10, "Test Mode 6", false));
    }

    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY) {
        // Panel background
        guiGraphics.fill(x, y, x + width, y + height, 0xFF0a0a0a);

        // Panel border - Green glow effect
        guiGraphics.fill(x, y, x + width, y + 1, 0xFF00FF00);
        guiGraphics.fill(x, y + height - 1, x + width, y + height, 0xFF00FF00);
        guiGraphics.fill(x, y, x + 1, y + height, 0xFF00FF00);
        guiGraphics.fill(x + width - 1, y, x + width, y + height, 0xFF00FF00);

        // Header background
        guiGraphics.fill(x + 1, y + 1, x + width - 1, y + headerHeight, 0xFF1a1a1a);
        guiGraphics.fill(x + 1, y + 1, x + width - 1, y + 2, 0xFF00FF00);

        // Title
        guiGraphics.drawString(null, title, x + 6, y + 7, 0xFF00FF00, false);

        // Scissor test for content area
        int contentY = y + headerHeight;
        int contentHeight = height - headerHeight;
        guiGraphics.enableScissor(x, contentY, x + width, y + height);

        // Render components
        int componentY = y + headerHeight + 5 - scrollOffset;
        for (AbstractComponent component : components) {
            component.setY(componentY);
            if (componentY + 15 > y + headerHeight && componentY < y + height) {
                component.render(guiGraphics, mouseX, mouseY);
            }
            componentY += 20;
        }

        guiGraphics.disableScissor();
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        int componentY = y + headerHeight + 5 - scrollOffset;
        for (AbstractComponent component : components) {
            component.setY(componentY);
            if (componentY + 15 > y + headerHeight && componentY < y + height) {
                if (component.isMouseOver(mouseX, mouseY)) {
                    component.onClick();
                    return true;
                }
            }
            componentY += 20;
        }
        return false;
    }

    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        return false;
    }

    public boolean mouseScrolled(double mouseX, double mouseY, double amount) {
        if (isMouseOver(mouseX, mouseY)) {
            scrollOffset -= (int) (amount * 5);
            int maxScroll = Math.max(0, (components.size() * 20) - (height - headerHeight - 10));
            scrollOffset = Math.max(0, Math.min(scrollOffset, maxScroll));
            return true;
        }
        return false;
    }

    public boolean isMouseOver(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public boolean isMouseOverHeader(double mouseX, double mouseY) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + headerHeight;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void setPosition(int x, int y) {
        this.x = Math.max(0, Math.min(x, 1000));
        this.y = Math.max(0, Math.min(y, 1000));
    }
}