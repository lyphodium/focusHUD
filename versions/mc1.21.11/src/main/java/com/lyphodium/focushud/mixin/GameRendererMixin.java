package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.FocusHudClient;
import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
            shift = At.Shift.BEFORE
        )
    )
    private void focushud$beginGuiExtraction(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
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
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
            shift = At.Shift.AFTER
        )
    )
    private void focushud$endGuiExtraction(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.endExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderSavingIndicator(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
            shift = At.Shift.BEFORE
        )
    )
    private void focushud$beginSavingIndicator(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.resumeExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderSavingIndicator(Lnet/minecraft/client/gui/GuiGraphics;Lnet/minecraft/client/DeltaTracker;)V",
            shift = At.Shift.AFTER
        )
    )
    private void focushud$endSavingIndicator(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.endExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderDebugOverlay(Lnet/minecraft/client/gui/GuiGraphics;)V",
            shift = At.Shift.BEFORE
        )
    )
    private void focushud$beginDebugOverlay(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.resumeExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderDebugOverlay(Lnet/minecraft/client/gui/GuiGraphics;)V",
            shift = At.Shift.AFTER
        )
    )
    private void focushud$endDebugOverlay(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.endExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderDeferredSubtitles()V",
            shift = At.Shift.BEFORE
        )
    )
    private void focushud$beginDeferredSubtitles(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.resumeExtraction();
    }

    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;renderDeferredSubtitles()V",
            shift = At.Shift.AFTER
        )
    )
    private void focushud$endDeferredSubtitles(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.endExtraction();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void focushud$cleanupHudState(DeltaTracker tickCounter, boolean tick, CallbackInfo ci) {
        HudRenderState.endFrame();
    }
}
