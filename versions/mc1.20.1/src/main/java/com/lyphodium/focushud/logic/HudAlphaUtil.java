package com.lyphodium.focushud.logic;

import net.minecraft.util.Mth;

public final class HudAlphaUtil {
    private HudAlphaUtil() {
    }

    public static int applyHudAlphaToColor(int color) {
        float hudAlpha = HudRenderState.getActiveExtractionAlpha();
        if (hudAlpha >= 0.999f) {
            return color;
        }
        return applyHudAlphaToColor(color, hudAlpha);
    }

    public static int applyHudAlphaToAlpha(int alpha) {
        float hudAlpha = HudRenderState.getActiveExtractionAlpha();
        if (hudAlpha >= 0.999f) {
            return alpha;
        }
        return applyHudAlphaToAlpha(alpha, hudAlpha);
    }

    public static int applyStoredHudAlphaToColor(int color, boolean apply) {
        if (!apply) {
            return color;
        }
        return applyHudAlphaToColor(color, HudRenderState.getHudAlpha());
    }

    public static int applyStoredHudAlphaToPremultipliedColor(int color, boolean apply) {
        if (!apply) {
            return color;
        }
        return applyHudAlphaToPremultipliedColor(color, HudRenderState.getHudAlpha());
    }

    public static int applyStoredHudAlphaToAlpha(int alpha, boolean apply) {
        if (!apply) {
            return alpha;
        }
        return applyHudAlphaToAlpha(alpha, HudRenderState.getHudAlpha());
    }

    private static int applyHudAlphaToColor(int color, float hudAlpha) {
        if (hudAlpha >= 0.999f) {
            return color;
        }
        int alpha = (color >>> 24) & 0xFF;
        if (alpha == 0) {
            return color;
        }
        int scaled = Mth.clamp(Math.round(alpha * hudAlpha), 0, 255);
        return (color & 0x00FFFFFF) | (scaled << 24);
    }

    private static int applyHudAlphaToPremultipliedColor(int color, float hudAlpha) {
        if (color == 0 || hudAlpha >= 0.999f) {
            return color;
        }
        int alpha = applyHudAlphaToAlpha((color >>> 24) & 0xFF, hudAlpha);
        int red = scaleChannel((color >>> 16) & 0xFF, hudAlpha);
        int green = scaleChannel((color >>> 8) & 0xFF, hudAlpha);
        int blue = scaleChannel(color & 0xFF, hudAlpha);
        return (alpha << 24) | (red << 16) | (green << 8) | blue;
    }

    private static int scaleChannel(int channel, float hudAlpha) {
        if (channel == 0) {
            return 0;
        }
        return Mth.clamp(Math.round(channel * hudAlpha), 0, 255);
    }

    private static int applyHudAlphaToAlpha(int alpha, float hudAlpha) {
        if (alpha == 0 || hudAlpha >= 0.999f) {
            return alpha;
        }
        return Mth.clamp(Math.round(alpha * hudAlpha), 0, 255);
    }
}
