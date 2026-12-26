package com.lyphodium.focushud;

import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(value = FocusHudClient.MOD_ID, dist = Dist.CLIENT)
public final class FocusHudClient {
    public static final String MOD_ID = "focushud";
    public static final String AUTHOR = "lyphodium";
    public static final String TEAM = "Ambar-Bochka Team";
    public static final String GITHUB_URL = "https://github.com/lyphodium";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static final String YACL_MOD_ID = "yet_another_config_lib_v3";
    private static HudFadeController hudFadeController;

    public FocusHudClient(ModContainer container) {
        FocusHudConfigManager.load();
        hudFadeController = new HudFadeController();
        NeoForgeLayerTracker.register();

        if (FocusHudPlatform.isModLoaded(YACL_MOD_ID)) {
            NeoForgeYaclCompat.register(container);
        }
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
