package com.effecthider;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

/** Tiny config stored in config/effecthider.properties. No extra libraries needed. */
public final class EffectHiderConfig {
    public enum Mode {
        SHOWN("Shown (vanilla)"),
        SHRUNK("Shrunk"),
        HIDDEN("Hidden");

        public final String label;

        Mode(String label) {
            this.label = label;
        }

        public Mode next() {
            Mode[] all = values();
            return all[(ordinal() + 1) % all.length];
        }
    }

    public static final int MIN_SCALE = 10;
    public static final int MAX_SCALE = 100;

    private static final EffectHiderConfig INSTANCE = new EffectHiderConfig();

    public Mode mode = Mode.HIDDEN;
    public int scalePercent = 50;

    private EffectHiderConfig() {
    }

    public static EffectHiderConfig get() {
        return INSTANCE;
    }

    private static Path file() {
        return FabricLoader.getInstance().getConfigDir().resolve("effecthider.properties");
    }

    public static void load() {
        Path path = file();
        if (!Files.exists(path)) {
            save();
            return;
        }
        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(path)) {
            props.load(in);
        } catch (IOException e) {
            return;
        }
        try {
            INSTANCE.mode = Mode.valueOf(props.getProperty("mode", "HIDDEN").trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            INSTANCE.mode = Mode.HIDDEN;
        }
        try {
            INSTANCE.scalePercent = clamp(Integer.parseInt(props.getProperty("scale", "50").trim()));
        } catch (NumberFormatException e) {
            INSTANCE.scalePercent = 50;
        }
    }

    public static void save() {
        Properties props = new Properties();
        props.setProperty("mode", INSTANCE.mode.name());
        props.setProperty("scale", Integer.toString(INSTANCE.scalePercent));
        try (OutputStream out = Files.newOutputStream(file())) {
            props.store(out, "Effect HUD Hider. mode = SHOWN, SHRUNK or HIDDEN. scale = 10 to 100 (percent, used when SHRUNK)");
        } catch (IOException ignored) {
        }
    }

    public static int clamp(int value) {
        return Math.max(MIN_SCALE, Math.min(MAX_SCALE, value));
    }
}
