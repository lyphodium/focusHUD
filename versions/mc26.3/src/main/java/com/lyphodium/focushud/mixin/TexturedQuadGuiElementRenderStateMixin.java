package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import net.minecraft.client.renderer.state.gui.BlitRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(BlitRenderState.class)
public abstract class TexturedQuadGuiElementRenderStateMixin {
    @ModifyVariable(
        method = "<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V",
        at = @At("HEAD"),
        argsOnly = true,
        index = 12
    )
    private static int focushud$scaleColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }
}
