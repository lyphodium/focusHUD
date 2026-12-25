package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudRenderState;
import com.lyphodium.focushud.logic.LegacyHudShaderState;
import net.minecraft.client.renderer.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
    @Inject(
        method = "render",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/gui/Gui;render(Lnet/minecraft/client/gui/GuiGraphics;F)V",
            shift = At.Shift.AFTER
        )
    )
    private void focushud$endGuiRender(float partialTick, long nanoTime, boolean renderLevel, CallbackInfo ci) {
        LegacyHudShaderState.endHud();
        HudRenderState.endExtraction();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void focushud$cleanupHudState(float partialTick, long nanoTime, boolean renderLevel, CallbackInfo ci) {
        LegacyHudShaderState.endHud();
        HudRenderState.endFrame();
    }
}
