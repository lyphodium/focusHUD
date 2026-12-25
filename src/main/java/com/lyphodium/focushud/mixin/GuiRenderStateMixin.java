package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaAware;
import com.lyphodium.focushud.logic.HudRenderState;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.state.gui.pip.PictureInPictureRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GuiRenderState.class)
public abstract class GuiRenderStateMixin {
    @Inject(method = "addItem", at = @At("HEAD"))
    private void focushud$markItem(GuiItemRenderState state, CallbackInfo ci) {
        if (((Object) state) instanceof HudAlphaAware aware) {
            aware.focushud$setApplyHudAlpha(HudRenderState.shouldApplyToCurrentElement());
        }
    }

    @Inject(method = "addPicturesInPictureState", at = @At("HEAD"))
    private void focushud$markSpecialElement(PictureInPictureRenderState state, CallbackInfo ci) {
        if (((Object) state) instanceof HudAlphaAware aware) {
            aware.focushud$setApplyHudAlpha(HudRenderState.shouldApplyToCurrentElement());
        }
    }
}
