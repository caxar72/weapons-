package com.weaponforge;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public final class WeaponForgeClient implements ClientModInitializer {
    private static KeyMapping openWorkshopKey;

    @Override
    public void onInitializeClient() {
        openWorkshopKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.weaponforge.open_workshop",
                GLFW.GLFW_KEY_P,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openWorkshopKey.consumeClick()) {
                if (client.screen == null) {
                    client.setScreen(new WorkshopScreen());
                }
            }
        });
    }
}
