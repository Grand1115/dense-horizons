package com.densehorizons;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class FogConfig {

    private static final Path CONFIG_PATH =
            Path.of("config", "dense-horizons.txt");

    public static void save() {

        try {

            Files.createDirectories(CONFIG_PATH.getParent());

            String content =
                    DenseHorizons.DENSE_FOG_ENABLED + "\n" +
                            DenseHorizons.CURRENT_PRESET.name() + "\n" +
                            DenseHorizons.FOG_STRENGTH;

            Files.writeString(CONFIG_PATH, content);

        } catch (IOException e) {
            DenseHorizons.LOGGER.error(
                    "Failed to save config",
                    e
            );
        }
    }

    public static void load() {

        try {

            if (!Files.exists(CONFIG_PATH)) {
                return;
            }

            String[] lines =
                    Files.readString(CONFIG_PATH).split("\n");

            if (lines.length >= 1) {
                DenseHorizons.DENSE_FOG_ENABLED =
                        Boolean.parseBoolean(lines[0]);
            }

            if (lines.length >= 2) {
                DenseHorizons.CURRENT_PRESET =
                        FogPreset.valueOf(lines[1]);
            }

            if (lines.length >= 3) {
                DenseHorizons.FOG_STRENGTH =
                        Float.parseFloat(lines[2]);
            }

        } catch (Exception e) {
            DenseHorizons.LOGGER.error(
                    "Failed to load config",
                    e
            );
        }
    }
}