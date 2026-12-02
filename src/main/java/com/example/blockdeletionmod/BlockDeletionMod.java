package com.example.blockdeletionmod;

import net.fabricmc.api.ModInitializer;

public class BlockDeletionMod implements ModInitializer {
    public static final String MOD_ID = "blockdeletionmod";

    @Override
    public void onInitialize() {
        ModCommands.init();
    }
}