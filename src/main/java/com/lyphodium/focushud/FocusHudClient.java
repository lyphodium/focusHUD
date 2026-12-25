package com.lyphodium.focushud;

import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FocusHudClient implements ClientModInitializer {
    public static final String MOD_ID = "focushud";
    public static final String AUTHOR = "lyphodium";
    public static final String TEAM = "Ambar-Bochka Team";
    public static final String GITHUB_URL = "https://github.com/lyphodium";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static HudFadeController hudFadeController;

    @Override
    public void onInitializeClient() {
        FocusHudConfigManager.load();
        hudFadeController = new HudFadeController();
    }

    public static void tick(Minecraft client) {
        HudFadeController controller = hudFadeController;
        if (controller != null) {
            controller.tick(client);
        }
    }

    public static HudFadeController getHudFadeController() {
        return hudFadeController;
    }
}
