package com.densehorizons;

import net.fabricmc.api.ModInitializer;
import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DenseHorizons implements ModInitializer {

	public static final String MOD_ID = "dense-horizons";

	public static final Logger LOGGER =
			LoggerFactory.getLogger(MOD_ID);

	public static boolean DENSE_FOG_ENABLED = true;
	public static boolean HEIGHT_FOG_ENABLED = true;

	public static FogPreset CURRENT_PRESET =
			FogPreset.DENSE;

	public static float FOG_STRENGTH = 1.0F;

	@Override
	public void onInitialize() {
		FogConfig.load();

		LOGGER.info(
				"Dense Horizons loaded - Preset: "
						+ CURRENT_PRESET.name()
		);
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(
				MOD_ID,
				path
		);
	}
}