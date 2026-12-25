package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.FocusHudClient;
import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import com.lyphodium.focushud.logic.HudRenderState;
import com.lyphodium.focushud.logic.LegacyHudShaderState;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class InGameHudMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "render", at = @At("HEAD"))
    private void focushud$beginGuiRender(GuiGraphics graphics, DeltaTracker tickCounter, CallbackInfo ci) {
        HudFadeController controller = FocusHudClient.getHudFadeController();
        FocusHudConfig config = FocusHudConfigManager.get();
        float alpha = 1.0f;
        boolean renderHud = controller != null
            && config.enabled
            && minecraft.screen == null
            && minecraft.level != null;
        if (renderHud) {
            alpha = controller.getCurrentAlpha();
        }
        HudRenderState.beginFrame(renderHud, alpha, !config.vanillaOnly);
        LegacyHudShaderState.beginHud(graphics, renderHud, alpha, !config.vanillaOnly);
    }

    @Inject(method = "renderSavingIndicator", at = @At("HEAD"))
    private void focushud$beginSaving(GuiGraphics graphics, DeltaTracker tickCounter, CallbackInfo ci) {
        HudFadeController controller = FocusHudClient.getHudFadeController();
        FocusHudConfig config = FocusHudConfigManager.get();
        boolean renderHud = controller != null
            && config.enabled
            && minecraft.screen == null
            && minecraft.level != null;
        float alpha = renderHud ? controller.getCurrentAlpha() : 1.0f;
        LegacyHudShaderState.beginHud(graphics, renderHud, alpha, !config.vanillaOnly);
        LegacyHudShaderState.enterVanillaPass();
    }

    @Inject(method = "renderSavingIndicator", at = @At("RETURN"))
    private void focushud$endSaving(GuiGraphics graphics, DeltaTracker tickCounter, CallbackInfo ci) {
        LegacyHudShaderState.exitVanillaPass();
        LegacyHudShaderState.endHud();
    }

    @Inject(method = "renderCameraOverlays", at = @At("HEAD"))
    private void focushud$enterCameraOverlays(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderCameraOverlays", at = @At("RETURN"))
    private void focushud$exitCameraOverlays(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderCrosshair", at = @At("HEAD"))
    private void focushud$enterCrosshair(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderCrosshair", at = @At("RETURN"))
    private void focushud$exitCrosshair(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderHotbarAndDecorations", at = @At("HEAD"))
    private void focushud$enterHotbar(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderHotbarAndDecorations", at = @At("RETURN"))
    private void focushud$exitHotbar(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderEffects", at = @At("HEAD"))
    private void focushud$enterEffects(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderEffects", at = @At("RETURN"))
    private void focushud$exitEffects(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderOverlayMessage", at = @At("HEAD"))
    private void focushud$enterOverlayMsg(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderOverlayMessage", at = @At("RETURN"))
    private void focushud$exitOverlayMsg(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderTitle", at = @At("HEAD"))
    private void focushud$enterTitle(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderTitle", at = @At("RETURN"))
    private void focushud$exitTitle(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderChat", at = @At("HEAD"))
    private void focushud$enterChat(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderChat", at = @At("RETURN"))
    private void focushud$exitChat(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"))
    private void focushud$enterScoreboard(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderScoreboardSidebar", at = @At("RETURN"))
    private void focushud$exitScoreboard(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderTabList", at = @At("HEAD"))
    private void focushud$enterTabList(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderTabList", at = @At("RETURN"))
    private void focushud$exitTabList(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderDemoOverlay", at = @At("HEAD"))
    private void focushud$enterDemo(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderDemoOverlay", at = @At("RETURN"))
    private void focushud$exitDemo(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderSleepOverlay", at = @At("HEAD"))
    private void focushud$enterSleep(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderSleepOverlay", at = @At("RETURN"))
    private void focushud$exitSleep(GuiGraphics g, DeltaTracker t, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }
}
