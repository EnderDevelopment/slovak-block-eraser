package com.example.blockdeletionmod;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import java.util.HashMap;
import java.util.Map;

public final class ModCommands {
    private static final Map<String, Block> slovakToBlockMap = new HashMap<>();

    static {
        slovakToBlockMap.put("kameň", Blocks.STONE);
        slovakToBlockMap.put("diamant", Blocks.DIAMOND_BLOCK);
        slovakToBlockMap.put("zlato", Blocks.GOLD_BLOCK);
        slovakToBlockMap.put("železo", Blocks.IRON_BLOCK);
        slovakToBlockMap.put("drevo", Blocks.OAK_LOG);
        slovakToBlockMap.put("tráva", Blocks.GRASS_BLOCK);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("lava", Blocks.LAVA);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
        slovakToBlockMap.put("štrk", Blocks.WATER);
    }

    private ModCommands() {
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(Commands.literal("deleteblock").executes(context -> {
                    ServerPlayer player = context.getSource().getPlayer();
                    if (player != null) {
                        HitResult hitResult = player.pick(5.0, 0.0f, false);
                        if (hitResult.getType() == HitResult.Type.BLOCK) {
                            BlockHitResult blockHitResult = (BlockHitResult) hitResult;
                            BlockState blockState = player.level().getBlockState(blockHitResult.getBlockPos());
                            Block block = blockState.getBlock();

                            for (Map.Entry<String, Block> entry : slovakToBlockMap.entrySet()) {
                                if (entry.getValue() == block) {
                                    player.level().destroyBlock(blockHitResult.getBlockPos(), true);
                                    player.sendSystemMessage(Component.literal("Deleted " + entry.getKey() + " block."));
                                    return Command.SINGLE_SUCCESS;
                                }
                            }
                            player.sendSystemMessage(Component.literal("No matching Slovak block name found."));
                        } else {
                            player.sendSystemMessage(Component.literal("No block targeted."));
                        }
                    }
                    return Command.SINGLE_SUCCESS;
                })));
    }
}