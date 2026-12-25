package com.lyphodium.focushud.logic;

import com.lyphodium.focushud.FocusHudLang;
import net.minecraft.network.chat.Component;

public enum FadeAnimation {
    LINEAR("focushud.config.fade_animation.linear") {
        @Override
        public float apply(float t) {
            return t;
        }
    },
    SMOOTHSTEP("focushud.config.fade_animation.smoothstep") {
        @Override
        public float apply(float t) {
            return t * t * (3.0f - 2.0f * t);
        }
    },
    EASE_IN_SINE("focushud.config.fade_animation.ease_in_sine") {
        @Override
        public float apply(float t) {
            return (float)(1.0 - Math.cos((t * Math.PI) / 2.0));
        }
    },
    EASE_OUT_SINE("focushud.config.fade_animation.ease_out_sine") {
        @Override
        public float apply(float t) {
            return (float)Math.sin((t * Math.PI) / 2.0);
        }
    },
    EASE_IN_OUT_SINE("focushud.config.fade_animation.ease_in_out_sine") {
        @Override
        public float apply(float t) {
            return (float)(-(Math.cos(Math.PI * t) - 1.0) / 2.0);
        }
    },
    EASE_IN_QUAD("focushud.config.fade_animation.ease_in_quad") {
        @Override
        public float apply(float t) {
            return t * t;
        }
    },
    EASE_OUT_QUAD("focushud.config.fade_animation.ease_out_quad") {
        @Override
        public float apply(float t) {
            float inv = 1.0f - t;
            return 1.0f - inv * inv;
        }
    },
    EASE_IN_OUT_QUAD("focushud.config.fade_animation.ease_in_out_quad") {
        @Override
        public float apply(float t) {
            if (t < 0.5f) {
                return 2.0f * t * t;
            }
            float inv = 1.0f - t;
            return 1.0f - 2.0f * inv * inv;
        }
    },
    EASE_IN_CUBIC("focushud.config.fade_animation.ease_in_cubic") {
        @Override
        public float apply(float t) {
            return t * t * t;
        }
    },
    EASE_OUT_CUBIC("focushud.config.fade_animation.ease_out_cubic") {
        @Override
        public float apply(float t) {
            float inv = 1.0f - t;
            return 1.0f - inv * inv * inv;
        }
    },
    EASE_IN_OUT_CUBIC("focushud.config.fade_animation.ease_in_out_cubic") {
        @Override
        public float apply(float t) {
            if (t < 0.5f) {
                return 4.0f * t * t * t;
            }
            float inv = 1.0f - t;
            return 1.0f - 4.0f * inv * inv * inv;
        }
    };

    private final String translationKey;

    FadeAnimation(String translationKey) {
        this.translationKey = translationKey;
    }

    public abstract float apply(float t);

    public Component getText() {
        return FocusHudLang.text(translationKey);
    }
}
