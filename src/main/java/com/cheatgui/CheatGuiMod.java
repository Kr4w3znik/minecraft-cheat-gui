package com.cheatgui;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.cheatgui.gui.ClickGuiScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

@Environment(EnvType.CLIENT)
public class CheatGuiMod implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("cheat-gui");
    private static boolean keyPressed = false;

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Cheat GUI Mod for Minecraft 1.21.1!");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.screen == null) {
                if (isKeyDown(GLFW.GLFW_KEY_INSERT)) {
                    if (!keyPressed) {
                        keyPressed = true;
                        client.setScreen(new ClickGuiScreen());
                    }
                } else {
                    keyPressed = false;
                }
            }
        });
    }

    private static boolean isKeyDown(int key) {
        long window = Minecraft.getInstance().getWindow().getHandle();
        return GLFW.glfwGetKey(window, key) == GLFW.GLFW_PRESS;
    }
}