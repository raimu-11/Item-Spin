package com.raimu.itemspin;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class ItemSpinClient implements ClientModInitializer {
    private static KeyBinding spinKey;

    @Override
    public void onInitializeClient() {
        spinKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.itemspin.spin",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_G,
                "category.itemspin.controls"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> SpinController.tick(spinKey.isPressed()));
    }
}
