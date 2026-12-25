package com.lyphodium.focushud;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

/**
 * Loads focusHUD translations directly from bundled JSON so UI strings work
 * identically with or without Fabric API's resource loader installed.
 */
public final class FocusHudLang {
    private static final Gson GSON = new Gson();
    private static final Type MAP_TYPE = new TypeToken<Map<String, String>>() {}.getType();

    private static String loadedLang;
    private static Map<String, String> fallback = Map.of();
    private static Map<String, String> active = Map.of();

    private FocusHudLang() {
    }

    public static MutableComponent text(String key, Object... args) {
        ensureLoaded();
        String pattern = active.getOrDefault(key, fallback.get(key));
        if (pattern == null) {
            return Component.translatable(key, args);
        }
        if (args.length == 0) {
            return Component.literal(pattern);
        }
        try {
            return Component.literal(String.format(Locale.ROOT, pattern, args));
        } catch (RuntimeException ignored) {
            return Component.literal(pattern);
        }
    }

    private static void ensureLoaded() {
        if (fallback.isEmpty()) {
            fallback = readLang("en_us");
        }
        Minecraft mc = Minecraft.getInstance();
        String current = (mc != null && mc.options != null && mc.options.languageCode != null)
            ? mc.options.languageCode
            : "en_us";
        if (current.equals(loadedLang)) {
            return;
        }
        loadedLang = current;
        active = "en_us".equals(current) ? fallback : readLang(current);
        if (active.isEmpty()) {
            active = fallback;
        }
    }

    private static Map<String, String> readLang(String code) {
        String path = "/assets/" + FocusHudClient.MOD_ID + "/lang/" + code + ".json";
        try (InputStream stream = FocusHudLang.class.getResourceAsStream(path)) {
            if (stream == null) {
                return Map.of();
            }
            try (InputStreamReader reader = new InputStreamReader(stream, StandardCharsets.UTF_8)) {
                Map<String, String> parsed = GSON.fromJson(reader, MAP_TYPE);
                return parsed != null ? parsed : Map.of();
            }
        } catch (IOException | RuntimeException e) {
            FocusHudClient.LOGGER.warn("Failed to read lang file {}", path, e);
            return Map.of();
        }
    }
}
