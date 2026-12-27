package com.reggarf.mods.better_lib.gui.screen;

import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModList;

/**
 * Handles registering config screens so the Mods menu "Config" button opens your BetterConfigScreen.
 */
public class BetterConfigScreenHandler {

    /**
     * Register a config screen factory for a given mod.
     *
     * @param modId   your mod id
     * @param factory function that creates your config screen
     */
    public static void register(String modId, ConfigScreenFactory factory) {
        ModList.getModContainerById(modId).ifPresent(container ->
                container.registerExtensionPoint(
                        ConfigScreenHandler.ConfigScreenFactory.class,
                        () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> factory.create(parent))
                )
        );
    }

    @FunctionalInterface
    public interface ConfigScreenFactory {
        Screen create(Screen parent);
    }
}
