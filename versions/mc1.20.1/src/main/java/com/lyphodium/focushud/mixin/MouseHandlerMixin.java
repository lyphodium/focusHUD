package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.compat.ModMenuHeadRenderer;
import net.minecraft.client.MouseHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MouseHandler.class)
public abstract class MouseHandlerMixin {
    @Inject(method = "onPress", at = @At("HEAD"), cancellable = true)
    private void focushud$onMousePress(long window, int button, int action, int mods, CallbackInfo ci) {
        if (action == 1 && button == 0 && ModMenuHeadRenderer.handleAuthorClick()) {
            ci.cancel();
        }
    }
}
