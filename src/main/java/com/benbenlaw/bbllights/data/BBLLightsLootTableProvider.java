package com.benbenlaw.bbllights.data;

import com.benbenlaw.bbllights.block.BBLLightsBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import java.util.Set;

public class BBLLightsLootTableProvider {

    public static class BlockLoot extends BlockLootSubProvider {

        public BlockLoot(LootTableSubProvider.Context context) {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags(), context);
        }

        @Override
        protected void generate() {
            dropSelf(BBLLightsBlocks.INVISIBLE_LIGHT_SPREADER.get());
        }

        // Only our blocks, the light block has noLootTable() so only the spreader needs one
        @Override
        public Iterable<Block> getKnownBlocks() {
            return BBLLightsBlocks.BLOCKS.getEntries().stream().map(block -> (Block) block.value()).toList();
        }
    }
}
