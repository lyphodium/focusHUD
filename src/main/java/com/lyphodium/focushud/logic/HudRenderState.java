package com.lyphodium.focushud.logic;

public final class HudRenderState {
    private static final ThreadLocal<State> STATE = ThreadLocal.withInitial(State::new);
    /** Fast global rejection for BufferBuilder hooks outside the short GUI extraction window. */
    private static volatile boolean extractionMayApplyAlpha;
    /** Fast global rejection for item/PiP blit hooks when the current frame is not dimmed. */
    private static volatile boolean frameMayApplyAlpha;

    private HudRenderState() {
    }

    public static void beginFrame(boolean active, float alpha, boolean allowModded) {
        State state = STATE.get();
        state.hudActive = active;
        state.allowModdedHud = allowModded;
        state.hudAlpha = Float.isFinite(alpha) ? Math.clamp(alpha, 0.0f, 1.0f) : 1.0f;
        state.extractionActive = true;
        state.vanillaPassDepth = 0;
        state.moddedPassDepth = 0;
        state.currentElementApply = false;
        boolean dimming = active && state.hudAlpha < 0.999f;
        extractionMayApplyAlpha = dimming;
        frameMayApplyAlpha = dimming;
    }

    public static void resumeExtraction() {
        State state = STATE.get();
        if (!state.hudActive) {
            return;
        }
        state.extractionActive = true;
        extractionMayApplyAlpha = state.hudAlpha < 0.999f;
    }

    public static void endExtraction() {
        STATE.get().extractionActive = false;
        extractionMayApplyAlpha = false;
    }

    public static void endFrame() {
        STATE.get().reset();
        extractionMayApplyAlpha = false;
        frameMayApplyAlpha = false;
    }

    public static void setVanillaPass(boolean active) {
        State state = STATE.get();
        if (active) {
            state.vanillaPassDepth++;
        } else if (state.vanillaPassDepth > 0) {
            state.vanillaPassDepth--;
        }
    }

    public static void setModdedPass(boolean active) {
        State state = STATE.get();
        if (active) {
            state.moddedPassDepth++;
        } else if (state.moddedPassDepth > 0) {
            state.moddedPassDepth--;
        }
    }

    public static boolean isHudRendering() {
        return shouldApplyToCurrentElement();
    }

    public static boolean mayApplyDuringExtraction() {
        return extractionMayApplyAlpha;
    }

    /**
     * Returns the active extraction alpha in a single ThreadLocal lookup, or
     * {@code 1.0f} when dimming should not be applied to the current element.
     */
    public static float getActiveExtractionAlpha() {
        if (!extractionMayApplyAlpha) {
            return 1.0f;
        }
        State state = STATE.get();
        if (!state.extractionActive || !state.hudActive) {
            return 1.0f;
        }
        if (!state.allowModdedHud && (state.vanillaPassDepth <= 0 || state.moddedPassDepth > 0)) {
            return 1.0f;
        }
        return state.hudAlpha;
    }

    public static boolean shouldApplyToItemOrPip(Object element) {
        if (!frameMayApplyAlpha) {
            return false;
        }
        State state = STATE.get();
        if (!state.hudActive || state.hudAlpha >= 0.999f) {
            return false;
        }
        return state.allowModdedHud
            || (element instanceof HudAlphaAware aware && aware.focushud$shouldApplyHudAlpha());
    }

    public static boolean shouldApplyToCurrentElement() {
        State state = STATE.get();
        if (!state.extractionActive || !state.hudActive) {
            return false;
        }
        return state.allowModdedHud || (state.vanillaPassDepth > 0 && state.moddedPassDepth <= 0);
    }

    public static boolean shouldApplyToAllElements() {
        State state = STATE.get();
        return state.hudActive && state.allowModdedHud;
    }

    public static void setCurrentElementApply(boolean apply) {
        STATE.get().currentElementApply = apply;
    }

    public static boolean getCurrentElementApply() {
        return STATE.get().currentElementApply;
    }

    public static float getHudAlpha() {
        return STATE.get().hudAlpha;
    }

    private static final class State {
        private boolean extractionActive;
        private int vanillaPassDepth;
        private int moddedPassDepth;
        private boolean hudActive;
        private boolean allowModdedHud = true;
        private float hudAlpha = 1.0f;
        private boolean currentElementApply;

        private void reset() {
            extractionActive = false;
            vanillaPassDepth = 0;
            moddedPassDepth = 0;
            hudActive = false;
            allowModdedHud = true;
            hudAlpha = 1.0f;
            currentElementApply = false;
        }
    }
}
