package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import net.minecraft.client.renderer.state.gui.GuiTextRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GuiTextRenderState.class)
public abstract class TextGuiElementRenderStateMixin {
    @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true, index = 6)
    private static int focushud$scaleTextColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }

    @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true, index = 7)
    private static int focushud$scaleBackgroundColorAlpha(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }
}
