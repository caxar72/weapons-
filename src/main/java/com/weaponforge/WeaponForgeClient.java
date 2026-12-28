package com.weaponforge;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class WeaponForgeClient implements ClientModInitializer {
    private static KeyBinding openWorkshop;

    @Override
    public void onInitializeClient() {
        openWorkshop = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.weaponforge.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_P,
                KeyBinding.Category.MISC
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openWorkshop.wasPressed()) {
                if (client.currentScreen == null) client.setScreen(new WeaponForgeScreen());
            }
        });
    }
}
