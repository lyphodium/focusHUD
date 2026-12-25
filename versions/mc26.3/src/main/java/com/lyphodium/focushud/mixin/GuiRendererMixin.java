package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.gui.render.GuiItemAtlas;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderer.class)
public abstract class GuiRendererMixin {
    @Inject(method = "submitBlitFromItemAtlas", at = @At("HEAD"))
    private void focushud$prepareItemBegin(GuiItemRenderState state, GuiItemAtlas.SlotView slotView, CallbackInfo ci) {
        HudRenderState.setCurrentElementApply(HudRenderState.shouldApplyToItemOrPip(state));
    }

    @ModifyArg(
        method = "submitBlitFromItemAtlas",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/state/gui/BlitRenderState;<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V"
        ),
        index = 11
    )
    private int focushud$scaleItemColor(int color) {
        return HudAlphaUtil.applyStoredHudAlphaToPremultipliedColor(
            color,
            HudRenderState.getCurrentElementApply()
        );
    }

    @Inject(method = "submitBlitFromItemAtlas", at = @At("RETURN"))
    private void focushud$prepareItemEnd(GuiItemRenderState state, GuiItemAtlas.SlotView slotView, CallbackInfo ci) {
        HudRenderState.setCurrentElementApply(false);
    }
}
