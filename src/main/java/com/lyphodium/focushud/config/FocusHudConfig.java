package com.lyphodium.focushud.config;

import com.lyphodium.focushud.logic.FadeAnimation;

public class FocusHudConfig {
    public static final int MIN_INACTIVITY_DELAY_SECONDS = 0;
    public static final int MAX_INACTIVITY_DELAY_SECONDS = 120;
    public static final int MIN_FADE_DURATION_SECONDS = 0;
    public static final int MAX_FADE_DURATION_SECONDS = 20;
    public static final float MIN_FADE_IN_DURATION_SECONDS = 0.0f;
    public static final float MAX_FADE_IN_DURATION_SECONDS = 5.0f;
    public static final float MIN_DIM_ALPHA = 0.05f;
    public static final float MAX_DIM_ALPHA = 1.0f;

    private static final int DEFAULT_INACTIVITY_DELAY_SECONDS = 8;
    private static final int DEFAULT_FADE_DURATION_SECONDS = 2;
    private static final float DEFAULT_FADE_IN_DURATION_SECONDS = 0.4f;
    private static final float DEFAULT_DIM_ALPHA = 0.4f;

    public boolean enabled = true;
    public boolean vanillaOnly = false;
    public int inactivityDelaySeconds = DEFAULT_INACTIVITY_DELAY_SECONDS;
    public int fadeDurationSeconds = DEFAULT_FADE_DURATION_SECONDS;
    public float fadeInDurationSeconds = DEFAULT_FADE_IN_DURATION_SECONDS;
    public float dimAlpha = DEFAULT_DIM_ALPHA;

    public boolean fadeWhenUnfocused = true;
    public boolean alwaysDim = false;

    public FadeAnimation fadeAnimation = FadeAnimation.SMOOTHSTEP;

    public boolean countMouseClicks = true;
    public boolean countHotbarChanges = true;
    public boolean countHudKeys = true;

    public static FocusHudConfig defaults() {
        return new FocusHudConfig();
    }

    public FocusHudConfig copy() {
        FocusHudConfig copy = new FocusHudConfig();
        return copy.copyFrom(this);
    }

    public FocusHudConfig copyFrom(FocusHudConfig source) {
        if (source == null) {
            return this;
        }
        enabled = source.enabled;
        vanillaOnly = source.vanillaOnly;
        inactivityDelaySeconds = source.inactivityDelaySeconds;
        fadeDurationSeconds = source.fadeDurationSeconds;
        fadeInDurationSeconds = source.fadeInDurationSeconds;
        dimAlpha = source.dimAlpha;
        fadeWhenUnfocused = source.fadeWhenUnfocused;
        alwaysDim = source.alwaysDim;
        fadeAnimation = source.fadeAnimation;
        countMouseClicks = source.countMouseClicks;
        countHotbarChanges = source.countHotbarChanges;
        countHudKeys = source.countHudKeys;
        return this;
    }

    public FocusHudConfig sanitize() {
        inactivityDelaySeconds = clamp(
            inactivityDelaySeconds,
            MIN_INACTIVITY_DELAY_SECONDS,
            MAX_INACTIVITY_DELAY_SECONDS
        );
        fadeDurationSeconds = clamp(
            fadeDurationSeconds,
            MIN_FADE_DURATION_SECONDS,
            MAX_FADE_DURATION_SECONDS
        );
        fadeInDurationSeconds = clampFinite(
            fadeInDurationSeconds,
            MIN_FADE_IN_DURATION_SECONDS,
            MAX_FADE_IN_DURATION_SECONDS,
            DEFAULT_FADE_IN_DURATION_SECONDS
        );
        dimAlpha = clampFinite(dimAlpha, MIN_DIM_ALPHA, MAX_DIM_ALPHA, DEFAULT_DIM_ALPHA);
        if (fadeAnimation == null) {
            fadeAnimation = FadeAnimation.SMOOTHSTEP;
        }
        return this;
    }

    private static int clamp(int value, int min, int max) {
        return Math.max(min, Math.min(max, value));
    }

    private static float clampFinite(float value, float min, float max, float fallback) {
        if (!Float.isFinite(value)) {
            return fallback;
        }
        return Math.max(min, Math.min(max, value));
    }
}
