package com.effecthider;

import net.fabricmc.api.ClientModInitializer;

public class EffectHiderMod implements ClientModInitializer {
    public static final String MOD_ID = "effecthider";

    @Override
    public void onInitializeClient() {
        EffectHiderConfig.load();
    }
}
