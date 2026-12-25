package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import net.minecraft.client.renderer.state.gui.ColoredRectangleRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ColoredRectangleRenderState.class)
public abstract class ColoredQuadGuiElementRenderStateMixin {
    @ModifyVariable(
        method = "<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIIILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V",
        at = @At("HEAD"),
        argsOnly = true,
        index = 8
    )
    private static int focushud$scaleStartColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }

    @ModifyVariable(
        method = "<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/client/gui/render/TextureSetup;Lorg/joml/Matrix3x2fc;IIIIIILnet/minecraft/client/gui/navigation/ScreenRectangle;Lnet/minecraft/client/gui/navigation/ScreenRectangle;)V",
        at = @At("HEAD"),
        argsOnly = true,
        index = 9
    )
    private static int focushud$scaleEndColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }
}
