package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaAware;
import net.minecraft.client.renderer.state.gui.GuiItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(GuiItemRenderState.class)
public abstract class ItemGuiElementRenderStateMixin implements HudAlphaAware {
    @Unique
    private boolean focushud$applyHudAlpha;

    @Override
    public boolean focushud$shouldApplyHudAlpha() {
        return focushud$applyHudAlpha;
    }

    @Override
    public void focushud$setApplyHudAlpha(boolean apply) {
        this.focushud$applyHudAlpha = apply;
    }
}
