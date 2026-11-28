package com.densehorizons.client.gui;

import com.densehorizons.DenseHorizons;
import com.densehorizons.FogConfig;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.network.chat.Component;

public class FogStrengthSlider extends AbstractSliderButton {

    public FogStrengthSlider(
            int x,
            int y,
            int width,
            int height
    ) {
        super(
                x,
                y,
                width,
                height,
                Component.literal("Fog Strength"),
                DenseHorizons.FOG_STRENGTH / 2.0F
        );

        updateMessage();
    }

    @Override
    protected void updateMessage() {

        int percent = (int)(this.value * 200.0);

        this.setMessage(
                Component.literal(
                        "Fog Strength: " + percent + "%"
                )
        );
    }

    @Override
    protected void applyValue() {

        DenseHorizons.FOG_STRENGTH =
                (float)this.value * 2.0F;

        FogConfig.save();
    }
}