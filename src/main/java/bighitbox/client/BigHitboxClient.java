package bighitbox.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class BigHitboxClient implements ClientModInitializer {

    public static boolean enabled = false;

    private static final KeyBinding.Category CATEGORY =
        KeyBinding.Category.create(Identifier.of("bighitbox", "main"));

    private static final KeyBinding TOGGLE_KEY =
        KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.bighitbox.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_H,
            CATEGORY
        ));

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (TOGGLE_KEY.wasPressed()) {
                enabled = !enabled;
                if (client.player != null) {
                    client.player.sendMessage(
                        net.minecraft.text.Text.literal(
                            "BigHitbox: " + (enabled ? "ON" : "OFF")
                        ),
                        true
                    );
                }
            }
        });
    }
}
