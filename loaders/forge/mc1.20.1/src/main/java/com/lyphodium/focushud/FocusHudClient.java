package com.lyphodium.focushud;

import com.lyphodium.focushud.logic.HudFadeController;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(FocusHudClient.MOD_ID)
public final class FocusHudClient {
    public static final String MOD_ID = "focushud";
    public static final String AUTHOR = "lyphodium";
    public static final String TEAM = "Ambar-Bochka Team";
    public static final String GITHUB_URL = "https://github.com/lyphodium";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static HudFadeController hudFadeController;

    public FocusHudClient() {
        if (FMLEnvironment.dist == Dist.CLIENT) {
            ForgeClientInit.init();
        }
    }

    static void setHudFadeController(HudFadeController controller) {
        hudFadeController = controller;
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
