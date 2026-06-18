package com.u02946arch.chaoscubed;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.options.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

/**
 * Chaos Cubed mod entrypoint (client-side). Minimal scaffold that registers the ShaderInjector.
 */
public class ChaosCubedMod implements ClientModInitializer {

    public static KeyBinding TOGGLE_GRID_KEY;

    @Override
    public void onInitializeClient() {
        System.out.println("Chaos Cubed: initializing (scaffold)");

        // Register keybinding (toggle debug grid)
        try {
            TOGGLE_GRID_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                    "key.chaoscubed.toggle_grid",
                    InputUtil.Type.KEYSYM,
                    GLFW.GLFW_KEY_G,
                    "category.chaoscubed.controls"
            ));
        } catch (Throwable t) {
            System.err.println("Failed to register keybinding (scaffold): " + t);
        }

        // Register shader injector (Resource reload listener)
        try {
            ShaderInjector injector = new ShaderInjector();
            ResourceManagerHelper.get(net.minecraft.resource.ResourceType.CLIENT_RESOURCES).registerReloadListener(injector);
            System.out.println("Registered ShaderInjector (scaffold)");
        } catch (Throwable t) {
            System.err.println("Failed to register ShaderInjector (scaffold): " + t);
        }

        // Additional initialization hooks (Iris detection etc.) would go here.
    }
}
