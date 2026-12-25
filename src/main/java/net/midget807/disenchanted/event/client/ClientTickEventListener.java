package net.midget807.disenchanted.event.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.midget807.disenchanted.registry.client.DisenchantedKeys;
import net.midget807.disenchanted.util.injector.PlayerInjector;

public class ClientTickEventListener {
    public static void execute() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (DisenchantedKeys.TOGGLE_ENVOY_REVEAL.consumeClick()) {
                if (client.player == null) return;

                ((PlayerInjector) client.player).disenchanted$setForceEnvoyReveal(!((PlayerInjector) client.player).disenchanted$shouldForceEnvoyReveal());
            }
        });
    }
}
