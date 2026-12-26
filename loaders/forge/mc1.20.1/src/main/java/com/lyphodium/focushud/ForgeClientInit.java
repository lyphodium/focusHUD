package com.lyphodium.focushud;

import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import com.lyphodium.focushud.logic.HudRenderState;
import com.lyphodium.focushud.logic.LegacyHudShaderState;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGuiEvent;
import net.minecraftforge.client.event.RenderGuiOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.EventPriority;

final class ForgeClientInit {
    private static final String YACL_MOD_ID = "yet_another_config_lib_v3";

    private ForgeClientInit() {
    }

    static void init() {
        FocusHudConfigManager.load();
        FocusHudClient.setHudFadeController(new HudFadeController());

        // ForgeGui.render overrides Gui.render without calling super, so frame
        // boundaries and overlay passes must be tracked via Forge's GUI events.
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, false, RenderGuiEvent.Pre.class, event -> {
            Minecraft minecraft = Minecraft.getInstance();
            HudFadeController controller = FocusHudClient.getHudFadeController();
            FocusHudConfig config = FocusHudConfigManager.get();
            boolean renderHud = controller != null
                && config.enabled
                && minecraft.screen == null
                && minecraft.level != null;
            float alpha = renderHud ? controller.getCurrentAlpha() : 1.0f;
            HudRenderState.beginFrame(renderHud, alpha, !config.vanillaOnly);
            LegacyHudShaderState.beginHud(event.getGuiGraphics(), renderHud, alpha, !config.vanillaOnly);
        });
        MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, false, RenderGuiEvent.Post.class, event -> {
            LegacyHudShaderState.endHud();
            HudRenderState.endExtraction();
        });
        MinecraftForge.EVENT_BUS.addListener(EventPriority.LOWEST, false, RenderGuiOverlayEvent.Pre.class, event -> {
            if ("minecraft".equals(event.getOverlay().id().getNamespace())) {
                LegacyHudShaderState.enterVanillaPass();
            } else {
                HudRenderState.setModdedPass(true);
                LegacyHudShaderState.setModdedPass(true);
            }
        });
        MinecraftForge.EVENT_BUS.addListener(EventPriority.HIGHEST, false, RenderGuiOverlayEvent.Post.class, event -> {
            if ("minecraft".equals(event.getOverlay().id().getNamespace())) {
                LegacyHudShaderState.exitVanillaPass();
            } else {
                LegacyHudShaderState.setModdedPass(false);
                HudRenderState.setModdedPass(false);
            }
        });

        if (FocusHudPlatform.isModLoaded(YACL_MOD_ID)) {
            ForgeYaclCompat.register();
        }
    }
}
