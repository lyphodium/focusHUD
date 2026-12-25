package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.FocusHudClient;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void focushud$onClientTick(CallbackInfo ci) {
        FocusHudClient.tick((Minecraft) (Object) this);
    }
}
