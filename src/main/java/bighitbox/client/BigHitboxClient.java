package bighitbox.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class BigHitboxClient implements ClientModInitializer {
    private boolean enabled = false;
    private boolean wasPressed = false;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            boolean pressed = GLFW.glfwGetKey(
                client.getWindow().getHandle(),
                GLFW.GLFW_KEY_H
            ) == GLFW.GLFW_PRESS;

            if (pressed && !wasPressed && client.player != null) {
                enabled = !enabled;
                client.player.sendMessage(
                    Text.literal("BigHitbox: " + (enabled ? "ON" : "OFF")),
                    true
                );
            }

            wasPressed = pressed;
        });
    }
}
