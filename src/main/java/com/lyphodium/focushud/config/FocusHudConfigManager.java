package com.lyphodium.focushud.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.lyphodium.focushud.FocusHudClient;
import com.lyphodium.focushud.logic.FadeAnimation;
import net.fabricmc.loader.api.FabricLoader;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.time.Instant;
import java.util.Locale;

public final class FocusHudConfigManager {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance()
        .getConfigDir()
        .resolve("focushud.json");

    private static volatile FocusHudConfig config = FocusHudConfig.defaults();

    private FocusHudConfigManager() {
    }

    public static FocusHudConfig get() {
        return config;
    }

    public static void load() {
        if (!Files.exists(CONFIG_PATH)) {
            config = FocusHudConfig.defaults();
            save();
            return;
        }

        try (BufferedReader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
            JsonElement element = JsonParser.parseReader(reader);
            if (element == null || !element.isJsonObject()) {
                throw new IllegalArgumentException("Config root must be a JSON object");
            }

            JsonObject object = element.getAsJsonObject();
            FocusHudConfig loaded = readConfig(object).sanitize();
            config = loaded;
            if (hasNonCanonicalValues(object, loaded)) {
                FocusHudClient.LOGGER.info("Repairing outdated or invalid values in focusHUD config.");
                writeConfig(loaded);
            }
        } catch (Exception e) {
            FocusHudClient.LOGGER.warn("Failed to load focusHUD config, using defaults.", e);
            config = FocusHudConfig.defaults();
            quarantineBrokenConfig();
            save();
        }
    }

    public static void save() {
        writeConfig(config.copy().sanitize());
    }

    /**
     * Persists a complete configuration before making it active. This keeps the
     * current runtime settings intact if the write fails.
     */
    public static boolean applyAndSave(FocusHudConfig candidate) {
        if (candidate == null) {
            FocusHudClient.LOGGER.warn("Refusing to save a null focusHUD config.");
            return false;
        }

        FocusHudConfig sanitized = candidate.copy().sanitize();
        if (!writeConfig(sanitized)) {
            return false;
        }

        config = sanitized;
        return true;
    }

    private static FocusHudConfig readConfig(JsonObject object) {
        FocusHudConfig loaded = FocusHudConfig.defaults();
        loaded.enabled = readBoolean(object, "enabled", loaded.enabled);
        loaded.vanillaOnly = readBoolean(object, "vanillaOnly", loaded.vanillaOnly);
        loaded.inactivityDelaySeconds = readInt(
            object,
            "inactivityDelaySeconds",
            loaded.inactivityDelaySeconds
        );
        loaded.fadeDurationSeconds = readInt(object, "fadeDurationSeconds", loaded.fadeDurationSeconds);
        loaded.fadeInDurationSeconds = readFloat(
            object,
            "fadeInDurationSeconds",
            loaded.fadeInDurationSeconds
        );

        if (object.has("dimAlpha")) {
            loaded.dimAlpha = readFloat(object, "dimAlpha", loaded.dimAlpha);
        } else if (object.has("unfocusedAlpha")) {
            loaded.dimAlpha = readFloat(object, "unfocusedAlpha", loaded.dimAlpha);
        } else if (object.has("minAlpha")) {
            loaded.dimAlpha = readFloat(object, "minAlpha", loaded.dimAlpha);
        }

        loaded.fadeWhenUnfocused = readBoolean(
            object,
            "fadeWhenUnfocused",
            loaded.fadeWhenUnfocused
        );
        loaded.alwaysDim = readBoolean(object, "alwaysDim", loaded.alwaysDim);
        loaded.fadeAnimation = readEnum(object, "fadeAnimation", loaded.fadeAnimation, FadeAnimation.class);
        loaded.countMouseClicks = readBoolean(object, "countMouseClicks", loaded.countMouseClicks);
        loaded.countHotbarChanges = readBoolean(
            object,
            "countHotbarChanges",
            loaded.countHotbarChanges
        );
        loaded.countHudKeys = readBoolean(object, "countHudKeys", loaded.countHudKeys);
        return loaded;
    }

    private static boolean hasNonCanonicalValues(JsonObject source, FocusHudConfig value) {
        JsonObject canonical = GSON.toJsonTree(value).getAsJsonObject();
        for (var entry : canonical.entrySet()) {
            JsonElement current = source.get(entry.getKey());
            if (current == null || !GSON.toJson(entry.getValue()).equals(GSON.toJson(current))) {
                return true;
            }
        }
        return false;
    }

    private static boolean writeConfig(FocusHudConfig value) {
        Path parent = CONFIG_PATH.getParent();
        Path temporary = null;
        try {
            Files.createDirectories(parent);
            temporary = Files.createTempFile(parent, "focushud-", ".tmp");
            try (BufferedWriter writer = Files.newBufferedWriter(temporary, StandardCharsets.UTF_8)) {
                GSON.toJson(value, writer);
            }

            try {
                Files.move(
                    temporary,
                    CONFIG_PATH,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
                );
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(temporary, CONFIG_PATH, StandardCopyOption.REPLACE_EXISTING);
            }
            return true;
        } catch (Exception e) {
            FocusHudClient.LOGGER.warn("Failed to save focusHUD config.", e);
            return false;
        } finally {
            if (temporary != null) {
                try {
                    Files.deleteIfExists(temporary);
                } catch (Exception e) {
                    FocusHudClient.LOGGER.debug("Failed to remove temporary focusHUD config file.", e);
                }
            }
        }
    }

    private static void quarantineBrokenConfig() {
        if (!Files.isRegularFile(CONFIG_PATH)) {
            return;
        }

        long timestamp = Instant.now().toEpochMilli();
        Path backup = CONFIG_PATH.resolveSibling("focushud.broken-" + timestamp + ".json");
        int suffix = 1;
        while (Files.exists(backup)) {
            backup = CONFIG_PATH.resolveSibling("focushud.broken-" + timestamp + "-" + suffix + ".json");
            suffix++;
        }
        try {
            Files.move(CONFIG_PATH, backup);
            FocusHudClient.LOGGER.warn("Moved invalid focusHUD config to '{}'.", backup.getFileName());
        } catch (Exception e) {
            FocusHudClient.LOGGER.warn("Failed to preserve invalid focusHUD config before recovery.", e);
        }
    }

    private static boolean readBoolean(JsonObject object, String key, boolean fallback) {
        JsonPrimitive primitive = primitive(object, key);
        if (primitive == null) {
            return fallback;
        }
        if (!primitive.isBoolean()) {
            warnInvalid(key);
            return fallback;
        }
        return primitive.getAsBoolean();
    }

    private static int readInt(JsonObject object, String key, int fallback) {
        JsonPrimitive primitive = primitive(object, key);
        if (primitive == null) {
            return fallback;
        }
        try {
            if (!primitive.isNumber()) {
                throw new NumberFormatException();
            }
            return primitive.getAsBigDecimal().intValueExact();
        } catch (ArithmeticException | NumberFormatException e) {
            warnInvalid(key);
            return fallback;
        }
    }

    private static float readFloat(JsonObject object, String key, float fallback) {
        JsonPrimitive primitive = primitive(object, key);
        if (primitive == null) {
            return fallback;
        }
        try {
            if (!primitive.isNumber()) {
                throw new NumberFormatException();
            }
            float value = primitive.getAsFloat();
            if (!Float.isFinite(value)) {
                throw new NumberFormatException();
            }
            return value;
        } catch (NumberFormatException e) {
            warnInvalid(key);
            return fallback;
        }
    }

    private static <E extends Enum<E>> E readEnum(
        JsonObject object,
        String key,
        E fallback,
        Class<E> enumClass
    ) {
        JsonPrimitive primitive = primitive(object, key);
        if (primitive == null) {
            return fallback;
        }
        try {
            if (!primitive.isString()) {
                throw new IllegalArgumentException();
            }
            return Enum.valueOf(enumClass, primitive.getAsString().trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            warnInvalid(key);
            return fallback;
        }
    }

    private static JsonPrimitive primitive(JsonObject object, String key) {
        JsonElement element = object.get(key);
        if (element == null || element.isJsonNull()) {
            return null;
        }
        if (!element.isJsonPrimitive()) {
            warnInvalid(key);
            return null;
        }
        return element.getAsJsonPrimitive();
    }

    private static void warnInvalid(String key) {
        FocusHudClient.LOGGER.warn("Ignoring invalid '{}' value in focusHUD config; using its default.", key);
    }
}
