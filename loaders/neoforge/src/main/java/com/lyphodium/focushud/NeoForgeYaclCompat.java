package com.lyphodium.focushud;

import com.lyphodium.focushud.ui.FocusHudConfigScreen;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

final class NeoForgeYaclCompat {
    private NeoForgeYaclCompat() {
    }

    static void register(ModContainer container) {
        container.registerExtensionPoint(
            IConfigScreenFactory.class,
            (modContainer, parent) -> FocusHudConfigScreen.create(parent)
        );
    }
}
