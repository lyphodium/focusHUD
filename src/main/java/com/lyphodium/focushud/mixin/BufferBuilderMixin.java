package com.lyphodium.focushud.mixin;

import com.lyphodium.focushud.logic.HudAlphaUtil;
import com.mojang.blaze3d.vertex.BufferBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(BufferBuilder.class)
public abstract class BufferBuilderMixin {
    @ModifyArg(
        method = "setColor(I)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/BufferBuilder;putRgba(JI)V"),
        index = 1
    )
    private int focushud$scalePackedColor(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }

    @ModifyArg(
        method = "addVertex(FFFIFFIIFFF)V",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/vertex/BufferBuilder;putRgba(JI)V"),
        index = 1
    )
    private int focushud$scaleVertexColor(int color) {
        return HudAlphaUtil.applyHudAlphaToColor(color);
    }

    @ModifyArg(
        method = "setColor(IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;",
        at = @At(value = "INVOKE", target = "Lorg/lwjgl/system/MemoryUtil;memPutByte(JB)V", ordinal = 3),
        index = 1
    )
    private byte focushud$scaleAlphaByte(byte alpha) {
        int unsigned = alpha & 0xFF;
        int scaled = HudAlphaUtil.applyHudAlphaToAlpha(unsigned);
        return (byte)scaled;
    }
}
