package net.midget807.disenchanted.registry.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.midget807.disenchanted.DisenchantedMain;
import net.minecraft.client.KeyMapping;

public class DisenchantedKeys {
    public static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(DisenchantedMain.id("main"));

    public static final KeyMapping TOGGLE_ENVOY_REVEAL = registerKeyboard("toggle_envoy_reveal", InputConstants.KEY_J);

    private static KeyMapping registerKeyboard(String name, int defaultKey) {
        return KeyMappingHelper.registerKeyMapping(
                new KeyMapping(
                        "key.disenchanted." + name,
                        InputConstants.Type.KEYBOARD,
                        defaultKey,
                        CATEGORY
                )
        );
    }

    public static void registerModKeys() {
        DisenchantedMain.LOGGER.info("(Client) Registering Disenchanted Keys");
    }
}
