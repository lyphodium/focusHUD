package com.lyphodium.focushud;

import com.lyphodium.focushud.ui.FocusHudConfigScreen;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

final class ForgeYaclCompat {
    private ForgeYaclCompat() {
    }

    static void register() {
        ModLoadingContext.get().registerExtensionPoint(
            ConfigScreenHandler.ConfigScreenFactory.class,
            () -> new ConfigScreenHandler.ConfigScreenFactory((mc, parent) -> FocusHudConfigScreen.create(parent))
        );
    }
}
