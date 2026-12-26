package com.lyphodium.focushud;

import com.lyphodium.focushud.logic.HudRenderState;
import com.lyphodium.focushud.logic.LegacyHudShaderState;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;
import net.neoforged.neoforge.common.NeoForge;

final class NeoForgeLayerTracker {
    private NeoForgeLayerTracker() {
    }

    static void register() {
        NeoForge.EVENT_BUS.addListener(EventPriority.LOWEST, false, RenderGuiLayerEvent.Pre.class, event -> {
            if ("minecraft".equals(event.getName().getNamespace())) {
                LegacyHudShaderState.enterVanillaPass();
                HudRenderState.setVanillaPass(true);
            } else {
                HudRenderState.setModdedPass(true);
                LegacyHudShaderState.setModdedPass(true);
            }
        });
        NeoForge.EVENT_BUS.addListener(EventPriority.HIGHEST, false, RenderGuiLayerEvent.Post.class, event -> {
            if ("minecraft".equals(event.getName().getNamespace())) {
                HudRenderState.setVanillaPass(false);
                LegacyHudShaderState.exitVanillaPass();
            } else {
                LegacyHudShaderState.setModdedPass(false);
                HudRenderState.setModdedPass(false);
            }
        });
    }
}
