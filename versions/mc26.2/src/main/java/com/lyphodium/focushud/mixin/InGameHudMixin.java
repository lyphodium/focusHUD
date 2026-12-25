package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
public abstract class InGameHudMixin {
    @Inject(method = "extractRenderState", at = @At("HEAD"))
    private void focushud$beginVanillaHud(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "extractRenderState", at = @At("RETURN"))
    private void focushud$endVanillaHud(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "extractSavingIndicator", at = @At("HEAD"))
    private void focushud$beginAutosaveIndicator(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "extractSavingIndicator", at = @At("RETURN"))
    private void focushud$endAutosaveIndicator(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "extractDebugOverlay", at = @At("HEAD"))
    private void focushud$beginDebugHud(GuiGraphicsExtractor context, CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "extractDebugOverlay", at = @At("RETURN"))
    private void focushud$endDebugHud(GuiGraphicsExtractor context, CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }

    @Inject(method = "extractDeferredSubtitles", at = @At("HEAD"))
    private void focushud$beginDeferredSubtitles(CallbackInfo ci) {
        HudRenderState.setVanillaPass(true);
    }

    @Inject(method = "extractDeferredSubtitles", at = @At("RETURN"))
    private void focushud$endDeferredSubtitles(CallbackInfo ci) {
        HudRenderState.setVanillaPass(false);
    }
}
