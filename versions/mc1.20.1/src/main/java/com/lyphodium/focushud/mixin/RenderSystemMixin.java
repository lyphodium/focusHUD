package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.LegacyHudShaderState;
import com.mojang.blaze3d.systems.RenderSystem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RenderSystem.class)
public abstract class RenderSystemMixin {
    @Inject(method = "setShaderColor", at = @At("HEAD"), cancellable = true)
    private static void focushud$scaleShaderColor(float r, float g, float b, float a, CallbackInfo ci) {
        float scaled = LegacyHudShaderState.interceptShaderColor(r, g, b, a);
        if (scaled != a) {
            ci.cancel();
            LegacyHudShaderState.applyScaledDirect(r, g, b, scaled);
        }
    }
}
