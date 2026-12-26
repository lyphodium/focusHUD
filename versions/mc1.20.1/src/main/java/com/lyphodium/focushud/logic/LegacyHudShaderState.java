package com.lyphodium.focushud.logic;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.util.Mth;

public final class LegacyHudShaderState {
    private static boolean inHud;
    private static boolean allowModded;
    private static int vanillaDepth;
    private static int moddedDepth;
    private static float hudAlpha = 1.0f;
    private static boolean applyingInternal;
    private static float savedR = 1.0f;
    private static float savedG = 1.0f;
    private static float savedB = 1.0f;
    private static float savedA = 1.0f;
    private static GuiGraphics activeGraphics;

    private LegacyHudShaderState() {
    }

    public static void beginHud(GuiGraphics graphics, boolean active, float alpha, boolean allowModdedHud) {
        float[] current = RenderSystem.getShaderColor();
        savedR = current[0];
        savedG = current[1];
        savedB = current[2];
        savedA = current[3];
        activeGraphics = graphics;
        inHud = active;
        allowModded = allowModdedHud;
        vanillaDepth = 0;
        moddedDepth = 0;
        hudAlpha = Float.isFinite(alpha) ? Mth.clamp(alpha, 0.0f, 1.0f) : 1.0f;
        if (inHud && allowModded && hudAlpha < 0.999f) {
            flush();
            applyScaledDirect(savedR, savedG, savedB, savedA * hudAlpha);
        }
    }

    public static void endHud() {
        if (!inHud && activeGraphics == null) {
            return;
        }
        flush();
        boolean restore = inHud && hudAlpha < 0.999f;
        inHud = false;
        vanillaDepth = 0;
        moddedDepth = 0;
        activeGraphics = null;
        if (restore) {
            applyScaledDirect(savedR, savedG, savedB, savedA);
        }
    }

    public static void enterVanillaPass() {
        if (!inHud) {
            return;
        }
        if (vanillaDepth++ == 0 && moddedDepth <= 0 && !allowModded && hudAlpha < 0.999f) {
            flush();
            applyScaledDirect(savedR, savedG, savedB, savedA * hudAlpha);
        }
    }

    public static void exitVanillaPass() {
        if (!inHud || vanillaDepth <= 0) {
            return;
        }
        if (--vanillaDepth == 0 && moddedDepth <= 0 && !allowModded && hudAlpha < 0.999f) {
            flush();
            applyScaledDirect(savedR, savedG, savedB, savedA);
        }
    }

    public static void setModdedPass(boolean active) {
        if (!inHud) {
            return;
        }
        if (active) {
            if (moddedDepth++ == 0 && vanillaDepth > 0 && !allowModded && hudAlpha < 0.999f) {
                flush();
                applyScaledDirect(savedR, savedG, savedB, savedA);
            }
        } else if (moddedDepth > 0) {
            if (--moddedDepth == 0 && vanillaDepth > 0 && !allowModded && hudAlpha < 0.999f) {
                flush();
                applyScaledDirect(savedR, savedG, savedB, savedA * hudAlpha);
            }
        }
    }

    public static float interceptShaderColor(float r, float g, float b, float a) {
        if (applyingInternal || !inHud) {
            return a;
        }
        savedR = r;
        savedG = g;
        savedB = b;
        savedA = a;
        if (hudAlpha < 0.999f && (allowModded || (vanillaDepth > 0 && moddedDepth <= 0))) {
            return a * hudAlpha;
        }
        return a;
    }

    public static void applyScaledDirect(float r, float g, float b, float a) {
        applyingInternal = true;
        try {
            RenderSystem.setShaderColor(r, g, b, a);
        } finally {
            applyingInternal = false;
        }
    }

    private static void flush() {
        if (activeGraphics != null) {
            activeGraphics.flush();
        }
    }
}
