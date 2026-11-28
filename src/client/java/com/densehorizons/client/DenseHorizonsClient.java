package com.densehorizons.client;
import com.densehorizons.FogConfig;
import com.densehorizons.DenseHorizons;
import com.densehorizons.FogPreset;
import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import com.densehorizons.client.gui.DenseHorizonsScreen;
public class DenseHorizonsClient implements ClientModInitializer {

	private static KeyMapping toggleFogKey;
	private static KeyMapping cyclePresetKey;
	private static KeyMapping openSettingsKey;
	@Override
	public void onInitializeClient() {

		openSettingsKey = KeyMappingHelper.registerKeyMapping(
				new KeyMapping(
						"key.densehorizons.settings",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_G,
						KeyMapping.Category.MISC
				)
		);

		toggleFogKey = KeyMappingHelper.registerKeyMapping(
				new KeyMapping(
						"key.densehorizons.togglefog",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_F8,
						KeyMapping.Category.MISC
				)
		);

		cyclePresetKey = KeyMappingHelper.registerKeyMapping(
				new KeyMapping(
						"key.densehorizons.cyclepreset",
						InputConstants.Type.KEYBOARD,
						InputConstants.KEY_F7,
						KeyMapping.Category.MISC
				)
		);

		ClientTickEvents.END_CLIENT_TICK.register(client -> {

			while (openSettingsKey.consumeClick()) {

				if (client.player != null) {

					client.gui.setScreen(
							new DenseHorizonsScreen()
					);
				}
			}

			while (toggleFogKey.consumeClick()) {

				DenseHorizons.DENSE_FOG_ENABLED =
						!DenseHorizons.DENSE_FOG_ENABLED;

				FogConfig.save();

				String message = DenseHorizons.DENSE_FOG_ENABLED
						? "Dense Horizons: Fog Enabled"
						: "Dense Horizons: Fog Disabled";

				if (client.player != null) {
					client.player.sendOverlayMessage(
							Component.literal(message)
					);
				}

				DenseHorizons.LOGGER.info(message);
			}

			while (cyclePresetKey.consumeClick()) {

				DenseHorizons.CURRENT_PRESET =
						switch (DenseHorizons.CURRENT_PRESET) {
							case LIGHT -> FogPreset.MEDIUM;
							case MEDIUM -> FogPreset.DENSE;
							case DENSE -> FogPreset.EXTREME;
							case EXTREME -> FogPreset.LIGHT;
						};

				String message =
						"Dense Horizons Preset: "
								+ DenseHorizons.CURRENT_PRESET.name();

				if (client.player != null) {
					client.player.sendOverlayMessage(
							Component.literal(message)
					);
				}

				DenseHorizons.LOGGER.info(message);
			}
		});
	}
}