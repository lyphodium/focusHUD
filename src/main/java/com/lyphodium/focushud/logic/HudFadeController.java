package com.lyphodium.focushud.logic;

import com.lyphodium.focushud.api.FocusHudApi;
import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;

public final class HudFadeController {
    private final InputActivityTracker activityTracker = new InputActivityTracker();
    private long lastActivityMs = Util.getMillis();
    private float currentAlpha = 1.0f;
    private float targetAlpha = 1.0f;
    private float transitionStartAlpha = 1.0f;
    private long transitionStartMs = lastActivityMs;
    private int transitionDurationMs;
    private boolean transitioning;
    private boolean lastFocused = true;
    private FadeAnimation transitionAnimation = FadeAnimation.SMOOTHSTEP;
    private long lastExternalActivitySequence = FocusHudApi.getActivitySequence();

    public void tick(Minecraft client) {
        FocusHudConfig config = FocusHudConfigManager.get();
        long now = Util.getMillis();

        if (!config.enabled) {
            reset(client, now);
            return;
        }

        if (client.player == null || client.level == null) {
            reset(client, now);
            return;
        }

        if (client.gui.screen() != null && !config.alwaysDim) {
            reset(client, now);
            return;
        }

        boolean focused = client.isWindowActive();
        if (focused && !lastFocused) {
            lastActivityMs = now;
        }
        lastFocused = focused;

        if (activityTracker.poll(client, config)) {
            lastActivityMs = now;
        }

        long externalActivitySequence = FocusHudApi.getActivitySequence();
        if (externalActivitySequence != lastExternalActivitySequence) {
            lastExternalActivitySequence = externalActivitySequence;
            lastActivityMs = now;
        }

        int delayMs = secondsToMillis(config.inactivityDelaySeconds);
        int fadeOutMs = secondsToMillis(config.fadeDurationSeconds);
        int fadeInMs = secondsToMillis(config.fadeInDurationSeconds);
        float dimAlpha = Float.isFinite(config.dimAlpha)
            ? Math.clamp(config.dimAlpha, 0.0f, 1.0f)
            : 1.0f;

        float desiredAlpha = 1.0f;
        if (config.alwaysDim) {
            desiredAlpha = dimAlpha;
        } else if (config.fadeWhenUnfocused && !focused) {
            desiredAlpha = dimAlpha;
        } else {
            long idleMs = now - lastActivityMs;
            if (idleMs > delayMs) {
                desiredAlpha = dimAlpha;
            }
        }

        FadeAnimation animation = config.fadeAnimation != null
            ? config.fadeAnimation
            : FadeAnimation.SMOOTHSTEP;
        transitionAnimation = animation;
        int durationMs = desiredAlpha < currentAlpha ? fadeOutMs : fadeInMs;
        setTargetAlpha(desiredAlpha, now, durationMs);
        updateAlpha(now, animation);
    }

    public float getCurrentAlpha() {
        if (!transitioning) {
            return currentAlpha;
        }
        updateAlpha(Util.getMillis(), transitionAnimation);
        return currentAlpha;
    }

    private static int secondsToMillis(int seconds) {
        if (seconds <= 0) {
            return 0;
        }
        return (int)Math.min((long)seconds * 1000L, Integer.MAX_VALUE);
    }

    private static int secondsToMillis(float seconds) {
        if (!Float.isFinite(seconds)) {
            return seconds > 0.0f ? Integer.MAX_VALUE : 0;
        }
        if (seconds <= 0.0f) {
            return 0;
        }
        return (int)Math.min(Math.round(seconds * 1000.0), Integer.MAX_VALUE);
    }

    private void reset(Minecraft client, long now) {
        currentAlpha = 1.0f;
        targetAlpha = 1.0f;
        transitionStartAlpha = 1.0f;
        transitionStartMs = now;
        transitionDurationMs = 0;
        transitioning = false;
        lastActivityMs = now;
        lastFocused = client.isWindowActive();
        lastExternalActivitySequence = FocusHudApi.getActivitySequence();
        activityTracker.clearPending();
    }

    private void setTargetAlpha(float desiredAlpha, long now, int durationMs) {
        desiredAlpha = Math.clamp(desiredAlpha, 0.0f, 1.0f);
        if (Math.abs(desiredAlpha - targetAlpha) < 1.0e-3f) {
            return;
        }
        targetAlpha = desiredAlpha;
        transitionStartAlpha = currentAlpha;
        transitionStartMs = now;
        transitionDurationMs = durationMs;
        transitioning = true;
    }

    private void updateAlpha(long now, FadeAnimation animation) {
        if (!transitioning) {
            return;
        }
        if (transitionDurationMs <= 0) {
            currentAlpha = targetAlpha;
            transitioning = false;
            return;
        }
        float t = (now - transitionStartMs) / (float) transitionDurationMs;
        if (t >= 1.0f) {
            currentAlpha = targetAlpha;
            transitioning = false;
            return;
        }
        t = Math.clamp(t, 0.0f, 1.0f);
        boolean fadingOut = targetAlpha < transitionStartAlpha;
        float eased = applyCurve(animation, t, fadingOut);
        currentAlpha = Mth.lerp(eased, transitionStartAlpha, targetAlpha);
    }

    private float applyCurve(FadeAnimation animation, float t, boolean fadingOut) {
        if (fadingOut) {
            return animation.apply(t);
        }
        return 1.0f - animation.apply(1.0f - t);
    }
}
