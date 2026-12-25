package com.lyphodium.focushud.api;

import java.util.concurrent.atomic.AtomicLong;

/**
 * Small interoperability surface for mods that want to keep focusHUD visible
 * after their own HUD activity.
 *
 * <p>The activity sequence is process-local, thread-safe and monotonically
 * non-decreasing. Consumers should signal activity instead of trying to
 * control focusHUD's fade state directly.</p>
 */
public final class FocusHudApi {
    private static final AtomicLong ACTIVITY_SEQUENCE = new AtomicLong();

    private FocusHudApi() {
    }

    /**
     * Records activity originating outside focusHUD.
     *
     * <p>This method is safe to call from any thread. focusHUD observes the
     * signal on its next client tick.</p>
     */
    public static void signalActivity() {
        long current;
        do {
            current = ACTIVITY_SEQUENCE.get();
            if (current == Long.MAX_VALUE) {
                return;
            }
        } while (!ACTIVITY_SEQUENCE.compareAndSet(current, current + 1L));
    }

    /**
     * Returns the current external-activity sequence.
     *
     * @return a thread-safe, monotonically non-decreasing sequence number
     */
    public static long getActivitySequence() {
        return ACTIVITY_SEQUENCE.get();
    }
}
