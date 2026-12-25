package com.lyphodium.focushud.ui;

import com.lyphodium.focushud.FocusHudClient;
import com.lyphodium.focushud.FocusHudLang;
import com.lyphodium.focushud.config.FocusHudConfig;
import com.lyphodium.focushud.config.FocusHudConfigManager;
import com.lyphodium.focushud.logic.FadeAnimation;
import dev.isxander.yacl3.api.ConfigCategory;
import dev.isxander.yacl3.api.Option;
import dev.isxander.yacl3.api.OptionDescription;
import dev.isxander.yacl3.api.OptionEventListener;
import dev.isxander.yacl3.api.OptionGroup;
import dev.isxander.yacl3.api.YetAnotherConfigLib;
import dev.isxander.yacl3.api.controller.BooleanControllerBuilder;
import dev.isxander.yacl3.api.controller.EnumDropdownControllerBuilder;
import dev.isxander.yacl3.api.controller.FloatSliderControllerBuilder;
import dev.isxander.yacl3.api.controller.IntegerSliderControllerBuilder;
import dev.isxander.yacl3.gui.YACLScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import java.util.function.Supplier;

public final class FocusHudConfigScreen {
    private static final String KEY_PREFIX = "focushud.config.";
    private static final ConfigSaveFailed CONFIG_SAVE_FAILED = new ConfigSaveFailed();

    private FocusHudConfigScreen() {
    }

    public static Screen create(Screen parent) {
        FocusHudConfig draft = FocusHudConfigManager.get().copy().sanitize();
        FocusHudConfig defaults = FocusHudConfig.defaults();
        AtomicReference<YACLScreen> screenReference = new AtomicReference<>();

        Option<Boolean> enabledOption = booleanOption(
            "enabled",
            "fade_out",
            defaults.enabled,
            () -> draft.enabled,
            value -> draft.enabled = value
        );
        Option<Boolean> alwaysDimOption = booleanOption(
            "always_dim",
            "always_dim",
            defaults.alwaysDim,
            () -> draft.alwaysDim,
            value -> draft.alwaysDim = value
        );
        Option<Boolean> fadeWhenUnfocusedOption = booleanOption(
            "fade_when_unfocused",
            "unfocused",
            defaults.fadeWhenUnfocused,
            () -> draft.fadeWhenUnfocused,
            value -> draft.fadeWhenUnfocused = value
        );
        Option<Float> dimAlphaOption = Option.<Float>createBuilder()
            .name(text("dim_alpha"))
            .description(previewDescription("dim_alpha.desc", "dim_levels"))
            .binding(defaults.dimAlpha, () -> draft.dimAlpha, value -> draft.dimAlpha = value)
            .controller(option -> FloatSliderControllerBuilder.create(option)
                .range(FocusHudConfig.MIN_DIM_ALPHA, FocusHudConfig.MAX_DIM_ALPHA)
                .step(0.01f)
                .formatValue(FocusHudConfigScreen::percentText))
            .build();

        Option<Integer> inactivityDelayOption = Option.<Integer>createBuilder()
            .name(text("inactivity_delay"))
            .description(previewDescription("inactivity_delay.desc", "fade_out"))
            .binding(
                defaults.inactivityDelaySeconds,
                () -> draft.inactivityDelaySeconds,
                value -> draft.inactivityDelaySeconds = value
            )
            .controller(option -> IntegerSliderControllerBuilder.create(option)
                .range(
                    FocusHudConfig.MIN_INACTIVITY_DELAY_SECONDS,
                    FocusHudConfig.MAX_INACTIVITY_DELAY_SECONDS
                )
                .step(1)
                .formatValue(FocusHudConfigScreen::secondsText))
            .build();
        Option<Integer> fadeDurationOption = Option.<Integer>createBuilder()
            .name(text("fade_duration"))
            .description(previewDescription("fade_duration.desc", "fade_out"))
            .binding(
                defaults.fadeDurationSeconds,
                () -> draft.fadeDurationSeconds,
                value -> draft.fadeDurationSeconds = value
            )
            .controller(option -> IntegerSliderControllerBuilder.create(option)
                .range(
                    FocusHudConfig.MIN_FADE_DURATION_SECONDS,
                    FocusHudConfig.MAX_FADE_DURATION_SECONDS
                )
                .step(1)
                .formatValue(FocusHudConfigScreen::secondsText))
            .build();
        Option<Float> fadeInDurationOption = Option.<Float>createBuilder()
            .name(text("fade_in_duration"))
            .description(previewDescription("fade_in_duration.desc", "wake_up"))
            .binding(
                defaults.fadeInDurationSeconds,
                () -> draft.fadeInDurationSeconds,
                value -> draft.fadeInDurationSeconds = value
            )
            .controller(option -> FloatSliderControllerBuilder.create(option)
                .range(
                    FocusHudConfig.MIN_FADE_IN_DURATION_SECONDS,
                    FocusHudConfig.MAX_FADE_IN_DURATION_SECONDS
                )
                .step(0.05f)
                .formatValue(FocusHudConfigScreen::secondsText))
            .build();
        Option<FadeAnimation> fadeAnimationOption = Option.<FadeAnimation>createBuilder()
            .name(text("fade_animation"))
            .description(FocusHudConfigScreen::animationDescription)
            .binding(
                defaults.fadeAnimation,
                () -> draft.fadeAnimation,
                value -> draft.fadeAnimation = value
            )
            .controller(option -> EnumDropdownControllerBuilder.create(option)
                .formatValue(FadeAnimation::getText))
            .build();

        Option<Boolean> countMouseClicksOption = booleanOption(
            "count_mouse_clicks",
            "wake_up",
            defaults.countMouseClicks,
            () -> draft.countMouseClicks,
            value -> draft.countMouseClicks = value
        );
        Option<Boolean> countHotbarChangesOption = booleanOption(
            "count_hotbar_changes",
            "hotbar",
            defaults.countHotbarChanges,
            () -> draft.countHotbarChanges,
            value -> draft.countHotbarChanges = value
        );
        Option<Boolean> countHudKeysOption = booleanOption(
            "count_hud_keys",
            "hud_keys",
            defaults.countHudKeys,
            () -> draft.countHudKeys,
            value -> draft.countHudKeys = value
        );
        Option<Boolean> vanillaOnlyOption = booleanOption(
            "vanilla_only",
            "fade_out",
            defaults.vanillaOnly,
            () -> draft.vanillaOnly,
            value -> draft.vanillaOnly = value
        );

        wireAvailability(
            enabledOption,
            alwaysDimOption,
            List.of(alwaysDimOption, dimAlphaOption, fadeDurationOption, fadeAnimationOption, vanillaOnlyOption),
            List.of(
                fadeWhenUnfocusedOption,
                inactivityDelayOption,
                fadeInDurationOption,
                countMouseClicksOption,
                countHotbarChangesOption,
                countHudKeysOption
            )
        );

        YetAnotherConfigLib yacl = YetAnotherConfigLib.createBuilder()
            .title(text("title"))
            .category(ConfigCategory.createBuilder()
                .name(text("category.main"))
                .group(OptionGroup.createBuilder()
                    .name(text("group.general"))
                    .option(enabledOption)
                    .option(alwaysDimOption)
                    .option(fadeWhenUnfocusedOption)
                    .option(dimAlphaOption)
                    .build())
                .group(OptionGroup.createBuilder()
                    .name(text("group.animation"))
                    .option(inactivityDelayOption)
                    .option(fadeDurationOption)
                    .option(fadeInDurationOption)
                    .option(fadeAnimationOption)
                    .build())
                .group(OptionGroup.createBuilder()
                    .name(text("group.activity"))
                    .option(countMouseClicksOption)
                    .option(countHotbarChangesOption)
                    .option(countHudKeysOption)
                    .build())
                .group(OptionGroup.createBuilder()
                    .name(text("group.compatibility"))
                    .collapsed(true)
                    .option(vanillaOnlyOption)
                    .build())
                .build())
            .save(() -> saveDraft(draft, screenReference))
            .screenInit(screenReference::set)
            .build();
        return new RetryingYaclScreen(yacl, parent);
    }

    private static Option<Boolean> booleanOption(
        String key,
        String previewName,
        boolean defaultValue,
        Supplier<Boolean> getter,
        Consumer<Boolean> setter
    ) {
        return Option.<Boolean>createBuilder()
            .name(text(key))
            .description(previewDescription(key + ".desc", previewName))
            .binding(defaultValue, getter, setter)
            .controller(option -> BooleanControllerBuilder.create(option)
                .coloured(true)
                .onOffFormatter())
            .build();
    }

    private static void wireAvailability(
        Option<Boolean> enabledOption,
        Option<Boolean> alwaysDimOption,
        List<Option<?>> enabledOptions,
        List<Option<?>> reactiveOptions
    ) {
        Runnable update = () -> {
            boolean enabled = enabledOption.pendingValue();
            enabledOptions.forEach(option -> option.setAvailable(enabled));

            boolean reactsToActivity = enabled && !alwaysDimOption.pendingValue();
            reactiveOptions.forEach(option -> option.setAvailable(reactsToActivity));
        };

        enabledOption.addEventListener((option, event) -> {
            if (event == OptionEventListener.Event.INITIAL || event == OptionEventListener.Event.STATE_CHANGE) {
                update.run();
            }
        });
        alwaysDimOption.addEventListener((option, event) -> {
            if (event == OptionEventListener.Event.INITIAL || event == OptionEventListener.Event.STATE_CHANGE) {
                update.run();
            }
        });
        update.run();
    }

    private static void saveDraft(
        FocusHudConfig draft,
        AtomicReference<YACLScreen> screenReference
    ) {
        if (FocusHudConfigManager.applyAndSave(draft)) {
            return;
        }

        draft.copyFrom(FocusHudConfigManager.get());
        YACLScreen screen = screenReference.get();
        if (screen != null) {
            screen.setSaveButtonMessage(text("save.failed"), text("save.failed.desc"));
        }
        throw CONFIG_SAVE_FAILED;
    }

    private static OptionDescription animationDescription(FadeAnimation value) {
        String animationKey = value.name().toLowerCase(Locale.ROOT);
        return OptionDescription.createBuilder()
            .text(
                text("fade_animation.desc"),
                text("fade_animation." + animationKey + ".desc")
            )
            .webpImage(previewId("animation"))
            .build();
    }

    private static OptionDescription previewDescription(String key, String previewName) {
        return OptionDescription.createBuilder()
            .text(text(key))
            .webpImage(previewId(previewName))
            .build();
    }

    private static Identifier previewId(String name) {
        return Identifier.fromNamespaceAndPath(
            FocusHudClient.MOD_ID,
            "textures/gui/previews/" + name + ".webp"
        );
    }

    private static Component text(String key) {
        return FocusHudLang.text(KEY_PREFIX + key);
    }

    private static Component secondsText(Integer value) {
        if (value <= 0) {
            return text("value.instant");
        }
        return FocusHudLang.text(KEY_PREFIX + "value.seconds", value);
    }

    private static Component secondsText(Float value) {
        if (value <= 0.0001f) {
            return text("value.instant");
        }
        return FocusHudLang.text(KEY_PREFIX + "value.seconds", formatSeconds(value));
    }

    private static String formatSeconds(float value) {
        String formatted = String.format(Locale.ROOT, "%.2f", value);
        if (formatted.endsWith("00")) {
            return formatted.substring(0, formatted.length() - 3);
        }
        if (formatted.endsWith("0")) {
            return formatted.substring(0, formatted.length() - 1);
        }
        return formatted;
    }

    private static Component percentText(Float value) {
        return FocusHudLang.text(KEY_PREFIX + "value.percent", Math.round(value * 100.0f));
    }

    private static final class RetryingYaclScreen extends YACLScreen {
        private RetryingYaclScreen(YetAnotherConfigLib config, Screen parent) {
            super(config, parent);
        }

        @Override
        public void finishOrSave() {
            try {
                super.finishOrSave();
            } catch (ConfigSaveFailed ignored) {
                // Keep the screen open and dirty so Save can be retried.
            }
        }
    }

    private static final class ConfigSaveFailed extends RuntimeException {
        private ConfigSaveFailed() {
            super(null, null, false, false);
        }
    }
}
