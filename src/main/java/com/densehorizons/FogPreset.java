package com.densehorizons;

public enum FogPreset {

    LIGHT(0.50F, 0.75F),
    MEDIUM(0.35F, 0.60F),
    DENSE(0.20F, 0.40F),
    EXTREME(0.10F, 0.25F);

    private final float startMultiplier;
    private final float endMultiplier;

    FogPreset(float startMultiplier, float endMultiplier) {
        this.startMultiplier = startMultiplier;
        this.endMultiplier = endMultiplier;
    }

    public float getStartMultiplier() {
        return startMultiplier;
    }

    public float getEndMultiplier() {
        return endMultiplier;
    }
}