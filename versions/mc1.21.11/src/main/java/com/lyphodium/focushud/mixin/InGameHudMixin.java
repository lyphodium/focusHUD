package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class InGameHudMixin {
    @Inject(method = "render", at = @At("HEAD"))
    private void focushud$beginVanillaHud(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void focushud$endVanillaHud(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "renderSavingIndicator", at = @At("HEAD"))
    private void focushud$beginAutosaveIndicator(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "renderSavingIndicator", at = @At("RETURN"))
    private void focushud$endAutosaveIndicator(GuiGraphics context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "renderDebugOverlay", at = @At("HEAD"))
    private void focushud$beginDebugHud(GuiGraphics context, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "renderDebugOverlay", at = @At("RETURN"))
    private void focushud$endDebugHud(GuiGraphics context, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "renderDeferredSubtitles", at = @At("HEAD"))
    private void focushud$beginDeferredSubtitles(CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "renderDeferredSubtitles", at = @At("RETURN"))
    private void focushud$endDeferredSubtitles(CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }
}
