package com.densehorizons.client.gui;

import com.densehorizons.DenseHorizons;
import com.densehorizons.FogConfig;
import com.densehorizons.FogPreset;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class DenseHorizonsScreen extends Screen {

    public DenseHorizonsScreen() {
        super(Component.literal("Dense Horizons"));
    }

    @Override
    protected void init() {

        int centerX = this.width / 2 - 100;

        this.addRenderableWidget(
                new FogStrengthSlider(
                        centerX,
                        40,
                        200,
                        20
                )
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal(
                                        "Fog: " +
                                                (DenseHorizons.DENSE_FOG_ENABLED
                                                        ? "ON"
                                                        : "OFF")
                                ),
                                button -> {

                                    DenseHorizons.DENSE_FOG_ENABLED =
                                            !DenseHorizons.DENSE_FOG_ENABLED;

                                    FogConfig.save();

                                    this.minecraft.gui.setScreen(
                                            new DenseHorizonsScreen()
                                    );
                                }
                        )
                        .bounds(
                                centerX,
                                70,
                                200,
                                20
                        )
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal(
                                        "Preset: "
                                                + DenseHorizons.CURRENT_PRESET.name()
                                ),
                                button -> {

                                    DenseHorizons.CURRENT_PRESET =
                                            switch (DenseHorizons.CURRENT_PRESET) {
                                                case LIGHT -> FogPreset.MEDIUM;
                                                case MEDIUM -> FogPreset.DENSE;
                                                case DENSE -> FogPreset.EXTREME;
                                                case EXTREME -> FogPreset.LIGHT;
                                            };

                                    FogConfig.save();

                                    this.minecraft.gui.setScreen(
                                            new DenseHorizonsScreen()
                                    );
                                }
                        )
                        .bounds(
                                centerX,
                                100,
                                200,
                                20
                        )
                        .build()
        );

        Button heightFogButton =
                Button.builder(
                                Component.literal(
                                        "Height Fog (WIP)"
                                ),
                                button -> {
                                }
                        )
                        .bounds(
                                centerX,
                                130,
                                200,
                                20
                        )
                        .build();

        heightFogButton.active = false;

        this.addRenderableWidget(heightFogButton);

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Reset To Defaults"),
                                button -> {

                                    DenseHorizons.DENSE_FOG_ENABLED = true;
                                    DenseHorizons.CURRENT_PRESET = FogPreset.DENSE;
                                    DenseHorizons.FOG_STRENGTH = 1.0F;
                                    DenseHorizons.HEIGHT_FOG_ENABLED = true;

                                    FogConfig.save();

                                    this.minecraft.gui.setScreen(
                                            new DenseHorizonsScreen()
                                    );
                                }
                        )
                        .bounds(
                                centerX,
                                170,
                                200,
                                20
                        )
                        .build()
        );

        this.addRenderableWidget(
                Button.builder(
                                Component.literal("Done"),
                                button -> this.onClose()
                        )
                        .bounds(
                                centerX,
                                220,
                                200,
                                20
                        )
                        .build()
        );
    }
}