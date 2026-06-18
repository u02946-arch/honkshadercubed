package com.u02946arch.chaoscubed;

import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.resource.ResourceManager;
import net.minecraft.resource.ResourceType;
import net.minecraft.util.Identifier;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

/**
 * Minimal shader injector scaffold. This listener scans shader resources and injects an include
 * for chaos_cubed.glsl at the top of GLSL shader files.
 *
 * Note: This is a scaffold and not a finished product. Real-world shader parsing is more complex
 * and the Iris shader loader integration will require additional work.
 */
public class ShaderInjector implements SimpleSynchronousResourceReloadListener {

    private static final Identifier ID = new Identifier("chaoscubed", "shader_injector");

    @Override
    public Identifier getFabricId() {
        return ID;
    }

    @Override
    public void reload(ResourceManager manager) {
        System.out.println("Chaos Cubed: ShaderInjector.reload() called — scanning resources (scaffold)");

        // This is only a demonstration. We will look for any resources with ".glsl", ".vsh", ".fsh" and print their paths.
        // We DON'T modify resources in this scaffold push; implementing a safe resource transform requires careful handling.

        try {
            Iterable<Identifier> ids = manager.findResources("shaders", s -> s.endsWith(".glsl") || s.endsWith(".vsh") || s.endsWith(".fsh"));
            for (Identifier id : ids) {
                System.out.println("Found shader resource: " + id.toString());
                // Example: read and log first line
                try (BufferedReader br = new BufferedReader(new InputStreamReader(manager.getResource(id).getInputStream(), StandardCharsets.UTF_8))) {
                    String first = br.readLine();
                    if (first != null) {
                        System.out.println("  first line: " + first);
                    }
                } catch (IOException e) {
                    // ignore per-resource failures in scaffold
                }
            }
        } catch (IOException e) {
            System.err.println("Error scanning shader resources (scaffold): " + e);
        }
    }
}
