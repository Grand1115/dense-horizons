package com.densehorizons.client.integration;

import com.densehorizons.client.gui.DenseHorizonsScreen;
import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

public class DenseHorizonsModMenu implements ModMenuApi {

    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {

        return parent -> new DenseHorizonsScreen();
    }
}