package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaAware;
import net.minecraft.client.gui.render.state.pip.GuiBannerResultRenderState;
import net.minecraft.client.gui.render.state.pip.GuiBookModelRenderState;
import net.minecraft.client.gui.render.state.pip.GuiEntityRenderState;
import net.minecraft.client.gui.render.state.pip.GuiProfilerChartRenderState;
import net.minecraft.client.gui.render.state.pip.GuiSignRenderState;
import net.minecraft.client.gui.render.state.pip.GuiSkinRenderState;
import net.minecraft.client.gui.render.state.pip.OversizedItemRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin({
    GuiBannerResultRenderState.class,
    GuiBookModelRenderState.class,
    GuiEntityRenderState.class,
    OversizedItemRenderState.class,
    GuiSignRenderState.class,
    GuiSkinRenderState.class,
    GuiProfilerChartRenderState.class
})
public abstract class SpecialGuiElementRenderStateMixin implements HudAlphaAware {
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
