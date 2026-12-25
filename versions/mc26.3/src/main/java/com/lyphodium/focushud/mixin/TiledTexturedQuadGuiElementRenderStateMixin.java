package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import net.minecraft.client.renderer.state.gui.TiledBlitRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(TiledBlitRenderState.class)
public abstract class TiledTexturedQuadGuiElementRenderStateMixin {
    @ModifyVariable(
        method = "<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2f;IIIIIIFFFFILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V",
        at = @At("HEAD"),
        argsOnly = true,
        index = 14
    )
    private static int focushud$scaleColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }
}
