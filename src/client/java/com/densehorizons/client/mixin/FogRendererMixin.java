package com.densehorizons.client.mixin;
import net.minecraft.core.Holder;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import com.densehorizons.DenseHorizons;
import com.densehorizons.FogPreset;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import com.densehorizons.AtmosphericCellManager;
@Mixin(FogRenderer.class)
public class FogRendererMixin {

    private static float currentRed = 1.0F;
    private static float currentGreen = 1.0F;
    private static float currentBlue = 1.0F;

    private static float targetRed = 1.0F;
    private static float targetGreen = 1.0F;
    private static float targetBlue = 1.0F;

    private static float currentBiomeFog = 1.0F;
    private static float targetBiomeFog = 1.0F;

    @Inject(
            method = "setupFog",
            at = @At("RETURN")
    )
    private void denseHorizons$setupFog(
            Camera camera,
            int renderDistanceInChunks,
            DeltaTracker deltaTracker,
            float darkenWorldAmount,
            ClientLevel level,
            CallbackInfoReturnable<FogData> cir
    ) {
        FogData fog = cir.getReturnValue();
        if (!DenseHorizons.DENSE_FOG_ENABLED) {
            return;
        }

        FogPreset preset = DenseHorizons.CURRENT_PRESET;

        fog.renderDistanceStart *= preset.getStartMultiplier();
        fog.renderDistanceEnd *= preset.getEndMultiplier();
        fog.renderDistanceStart *= 0.10F;
        fog.renderDistanceEnd *= 1.20F;
        fog.renderDistanceStart *= DenseHorizons.FOG_STRENGTH;
        fog.renderDistanceEnd *= DenseHorizons.FOG_STRENGTH;

        if (DenseHorizons.HEIGHT_FOG_ENABLED) {

            double playerY = camera.position().y;

            float heightFactor = (float)(
                    0.30D + (playerY / 150.0D)
            );

            if (heightFactor < 0.60F) {
                heightFactor = 0.60F;
            }

            if (heightFactor > 1.40F) {
                heightFactor = 1.40F;
            }

            fog.renderDistanceStart *= heightFactor;
            fog.renderDistanceEnd *= heightFactor;
        }
        Holder<Biome> biome = level.getBiome(camera.blockPosition());
        System.out.println(
                level.getBiome(camera.blockPosition())
        );

        int x = camera.blockPosition().getX();
        int z = camera.blockPosition().getZ();

        float atmosphericCell =
                AtmosphericCellManager.getAtmosphereFactor(x, z);

        targetRed = 1.0F;
        targetGreen = 1.0F;
        targetBlue = 1.0F;
        targetBiomeFog = 1.0F;

        if (biome.is(Biomes.SWAMP)) {

            targetBiomeFog = 0.90F;

            targetRed = 0.85F;
            targetGreen = 0.95F;
            targetBlue = 0.85F;

        } else if (biome.is(Biomes.MANGROVE_SWAMP)) {

            targetBiomeFog = 0.88F;

            targetRed = 0.75F;
            targetGreen = 0.90F;
            targetBlue = 0.75F;

        } else if (biome.is(Biomes.DARK_FOREST)) {

            targetBiomeFog = 0.92F;

            targetRed = 0.45F;
            targetGreen = 0.50F;
            targetBlue = 0.45F;

        } else if (biome.is(Biomes.TAIGA)) {

            targetBiomeFog = 0.95F;

            targetRed = 0.90F;
            targetGreen = 0.95F;
            targetBlue = 1.10F;

        } else if (biome.is(Biomes.SNOWY_TAIGA)) {

            targetBiomeFog = 0.94F;

            targetRed = 0.95F;
            targetGreen = 1.00F;
            targetBlue = 1.20F;

        } else if (biome.is(Biomes.SNOWY_PLAINS)) {

            targetBiomeFog = 0.95F;

            targetRed = 0.95F;
            targetGreen = 1.00F;
            targetBlue = 1.15F;

        } else if (biome.is(Biomes.JUNGLE)) {

            targetBiomeFog = 0.92F;

            targetRed = 0.75F;
            targetGreen = 0.95F;
            targetBlue = 0.75F;

        } else if (biome.is(Biomes.OCEAN)) {

            targetBiomeFog = 0.96F;

            targetRed = 0.85F;
            targetGreen = 0.90F;
            targetBlue = 1.05F;

        } else if (biome.is(Biomes.DEEP_OCEAN)) {

            targetBiomeFog = 0.95F;

            targetRed = 0.75F;
            targetGreen = 0.85F;
            targetBlue = 1.10F;

        } else if (biome.is(Biomes.RIVER)) {

            targetBiomeFog = 0.97F;

            targetRed = 0.85F;
            targetGreen = 0.90F;
            targetBlue = 1.05F;

        } else if (biome.is(Biomes.BEACH)) {

            targetBiomeFog = 0.98F;

            targetRed = 1.05F;
            targetGreen = 1.00F;
            targetBlue = 0.95F;

        } else if (biome.is(Biomes.DESERT)) {

            targetBiomeFog = 1.02F;

            targetRed = 1.15F;
            targetGreen = 1.05F;
            targetBlue = 0.80F;

        } else if (biome.is(Biomes.BADLANDS)) {

            targetBiomeFog = 1.03F;

            targetRed = 1.20F;
            targetGreen = 0.90F;
            targetBlue = 0.75F;

        } else if (biome.is(Biomes.MUSHROOM_FIELDS)) {

            targetBiomeFog = 0.95F;

            targetRed = 1.00F;
            targetGreen = 0.90F;
            targetBlue = 1.10F;
        }

        float blendSpeed = 0.05F;

        currentRed += (targetRed - currentRed) * blendSpeed;
        currentGreen += (targetGreen - currentGreen) * blendSpeed;
        currentBlue += (targetBlue - currentBlue) * blendSpeed;

        currentBiomeFog +=
                (targetBiomeFog - currentBiomeFog) * blendSpeed;

        fog.renderDistanceStart *= currentBiomeFog;
        fog.renderDistanceEnd *= currentBiomeFog;

        fog.environmentalStart *= currentBiomeFog;
        fog.environmentalEnd *= currentBiomeFog;

        fog.skyEnd *= 0.25F;
        fog.cloudEnd *= 0.25F;

        fog.color.mul(
                currentRed,
                currentGreen,
                currentBlue,
                1.0F
        );
    }
}

