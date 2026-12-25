package com.lyphodium.focushud.logic;

import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

import java.util.concurrent.atomic.AtomicBoolean;

public final class InputActivityTracker {
    private static final AtomicBoolean PENDING_KEY_ACTIVITY = new AtomicBoolean();
    private int lastHotbarSlot = -1;

    /**
     * Captures discrete key presses and mouse clicks that may begin and end
     * between client ticks without staying pressed at END_CLIENT_TICK.
     */
    public static void recordKeyClick(InputConstants.Key key) {
        if (key == null || InputConstants.UNKNOWN.equals(key) || PENDING_KEY_ACTIVITY.get()) {
            return;
        }
        FocusHudConfig config = FocusHudConfigManager.get();
        if (!config.enabled || config.alwaysDim) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.player == null || client.level == null || client.gui.screen() != null) {
            return;
        }
        Options options = client.options;
        if (options == null) {
            return;
        }
        if (matchesEnabledActivityKey(options, config, key)) {
            PENDING_KEY_ACTIVITY.set(true);
        }
    }

    public void clearPending() {
        PENDING_KEY_ACTIVITY.set(false);
    }

    public boolean poll(Minecraft client, FocusHudConfig config) {
        boolean activity = PENDING_KEY_ACTIVITY.getAndSet(false);
        if (client.player == null) {
            lastHotbarSlot = -1;
            return false;
        }

        Options options = client.options;

        if (!activity && config.countMouseClicks) {
            activity = options.keyAttack.isDown()
                || options.keyUse.isDown()
                || options.keyPickItem.isDown();
        }

        if (!activity && config.countHudKeys) {
            activity = options.keyInventory.isDown()
                || options.keyDrop.isDown()
                || options.keySwapOffhand.isDown()
                || options.keyChat.isDown()
                || options.keyCommand.isDown()
                || options.keyPlayerList.isDown();
        }

        int slot = client.player.getInventory().getSelectedSlot();
        if (config.countHotbarChanges) {
            if (!activity && lastHotbarSlot != -1 && slot != lastHotbarSlot) {
                activity = true;
            }
            if (!activity) {
                for (KeyMapping key : options.keyHotbarSlots) {
                    if (key.isDown()) {
                        activity = true;
                        break;
                    }
                }
            }
        }
        lastHotbarSlot = slot;

        return activity;
    }

    private static boolean matchesEnabledActivityKey(
        Options options,
        FocusHudConfig config,
        InputConstants.Key key
    ) {
        if (config.countMouseClicks
                && (options.keyAttack.matches(key)
                    || options.keyUse.matches(key)
                    || options.keyPickItem.matches(key))) {
            return true;
        }
        if (config.countHudKeys
                && (options.keyInventory.matches(key)
                    || options.keyDrop.matches(key)
                    || options.keySwapOffhand.matches(key)
                    || options.keyChat.matches(key)
                    || options.keyCommand.matches(key)
                    || options.keyPlayerList.matches(key))) {
            return true;
        }
        if (config.countHotbarChanges) {
            for (KeyMapping hotbarKey : options.keyHotbarSlots) {
                if (hotbarKey.matches(key)) {
                    return true;
                }
            }
        }
        return false;
    }
}
