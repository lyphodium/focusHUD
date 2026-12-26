package com.lyphodium.focushud;

import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Path;

public final class FocusHudPlatform {
    private FocusHudPlatform() {
    }

    public static Path getConfigDir() {
        return FabricLoader.getInstance().getConfigDir();
    }

    public static boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }
}
