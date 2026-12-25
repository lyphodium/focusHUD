package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.FocusHudClient;
import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.HudFadeController;
import com.lyphodium.focushud.logic.HudRenderState;
import com.lyphodium.focushud.logic.LegacyHudShaderState;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.PlayerRideableJumping;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Gui.class)
public abstract class InGameHudMixin {
    @Shadow
    @Final
    private Minecraft minecraft;

    @Inject(method = "render", at = @At("HEAD"))
    private void focushud$beginGuiRender(GuiGraphics graphics, float partialTick, CallbackInfo ci) {
        HudFadeController controller = FocusHudClient.getHudFadeController();
        FocusHudConfig config = FocusHudConfigManager.get();
        float alpha = 1.0f;
        boolean renderHud = controller != null
            && config.enabled
            && minecraft.screen == null
            && minecraft.level != null;
        if (renderHud) {
            alpha = controller.getCurrentAlpha();
        }
        HudRenderState.beginFrame(renderHud, alpha, !config.vanillaOnly);
        LegacyHudShaderState.beginHud(graphics, renderHud, alpha, !config.vanillaOnly);
        LegacyHudShaderState.enterVanillaPass();
    }

    @Inject(method = "render", at = @At("RETURN"))
    private void focushud$endGuiRender(GuiGraphics graphics, float partialTick, CallbackInfo ci) {
        LegacyHudShaderState.exitVanillaPass();
    }

    @Inject(method = "renderHotbar", at = @At("HEAD"))
    private void focushud$enterHotbar(float partialTick, GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderHotbar", at = @At("RETURN"))
    private void focushud$exitHotbar(float partialTick, GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderCrosshair", at = @At("HEAD"))
    private void focushud$enterCrosshair(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderCrosshair", at = @At("RETURN"))
    private void focushud$exitCrosshair(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderEffects", at = @At("HEAD"))
    private void focushud$enterEffects(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderEffects", at = @At("RETURN"))
    private void focushud$exitEffects(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderExperienceBar", at = @At("HEAD"))
    private void focushud$enterXp(GuiGraphics g, int x, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderExperienceBar", at = @At("RETURN"))
    private void focushud$exitXp(GuiGraphics g, int x, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderJumpMeter", at = @At("HEAD"))
    private void focushud$enterJump(PlayerRideableJumping mount, GuiGraphics g, int x, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderJumpMeter", at = @At("RETURN"))
    private void focushud$exitJump(PlayerRideableJumping mount, GuiGraphics g, int x, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderSelectedItemName", at = @At("HEAD"))
    private void focushud$enterItemName(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderSelectedItemName", at = @At("RETURN"))
    private void focushud$exitItemName(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderPlayerHealth", at = @At("HEAD"))
    private void focushud$enterHealth(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderPlayerHealth", at = @At("RETURN"))
    private void focushud$exitHealth(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderVehicleHealth", at = @At("HEAD"))
    private void focushud$enterVehicleHealth(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderVehicleHealth", at = @At("RETURN"))
    private void focushud$exitVehicleHealth(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderDemoOverlay", at = @At("HEAD"))
    private void focushud$enterDemo(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderDemoOverlay", at = @At("RETURN"))
    private void focushud$exitDemo(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }

    @Inject(method = "renderSavingIndicator", at = @At("HEAD"))
    private void focushud$enterSaving(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.enterVanillaPass(); }
    @Inject(method = "renderSavingIndicator", at = @At("RETURN"))
    private void focushud$exitSaving(GuiGraphics g, CallbackInfo ci) { LegacyHudShaderState.exitVanillaPass(); }
}
