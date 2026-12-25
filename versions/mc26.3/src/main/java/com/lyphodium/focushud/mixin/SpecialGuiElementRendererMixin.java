package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PictureInPictureRenderer.class)
public abstract class SpecialGuiElementRendererMixin {
    @Inject(method = "blitTexture", at = @At("HEAD"))
    private void focushud$beginSpecialElement(PictureInPictureRenderState element, GuiRenderState state, CallbackInfo ci) {
        HudRenderState.setCurrentElementApply(HudRenderState.shouldApplyToItemOrPip(element));
    }

    @ModifyArg(
        method = "blitTexture",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
        ),
        index = 11
    )
    private int focushud$scaleSpecialColor(int color) {
        return HudAlphaUtil.applyStoredHudAlphaToPremultipliedColor(
            color,
            HudRenderState.getCurrentElementApply()
        );
    }

    @Inject(method = "blitTexture", at = @At("RETURN"))
    private void focushud$endSpecialElement(PictureInPictureRenderState element, GuiRenderState state, CallbackInfo ci) {
        HudRenderState.setCurrentElementApply(false);
    }
}
