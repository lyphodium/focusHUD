package com.lyphodium.focushud.logic;

import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.mixin.KeyMappingAccessor;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

import java.util.concurrent.atomic.AtomicBoolean;

public final class InputActivityTracker {
    private static final AtomicBoolean PENDING_KEY_ACTIVITY = new AtomicBoolean();
    private int lastHotbarSlot = -1;

    public static void recordKeyClick(InputConstants.Key key) {
        if (key == null || InputConstants.UNKNOWN.equals(key) || PENDING_KEY_ACTIVITY.get()) {
            return;
        }
        FocusHudConfig config = FocusHudConfigManager.get();
        if (!config.enabled || config.alwaysDim) {
            return;
        }
        Minecraft client = Minecraft.getInstance();
        if (client == null || client.player == null || client.level == null || client.screen != null) {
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

    private static boolean matchesKey(KeyMapping mapping, InputConstants.Key key) {
        return key.equals(((KeyMappingAccessor) mapping).focushud$getKey());
    }

    private static boolean matchesEnabledActivityKey(
        Options options,
        FocusHudConfig config,
        InputConstants.Key key
    ) {
        if (config.countMouseClicks
                && (matchesKey(options.keyAttack, key)
                    || matchesKey(options.keyUse, key)
                    || matchesKey(options.keyPickItem, key))) {
            return true;
        }
        if (config.countHudKeys
                && (matchesKey(options.keyInventory, key)
                    || matchesKey(options.keyDrop, key)
                    || matchesKey(options.keySwapOffhand, key)
                    || matchesKey(options.keyChat, key)
                    || matchesKey(options.keyCommand, key)
                    || matchesKey(options.keyPlayerList, key))) {
            return true;
        }
        if (config.countHotbarChanges) {
            for (KeyMapping hotbarKey : options.keyHotbarSlots) {
                if (matchesKey(hotbarKey, key)) {
                    return true;
                }
            }
        }
        return false;
    }
}
