package com.benbenlaw.bbllights.data;

import com.benbenlaw.bbllights.BBLLights;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = BBLLights.MOD_ID)
public class DataGenerators {

    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        // "minecraft" is needed for the netherite smithing recipe, which is saved under its namespace
        event.gatherFor(BBLLights.MOD_ID, "minecraft")
                .lootTable(new LootTableProvider.SubProviderEntry(BBLLightsLootTableProvider.BlockLoot::new, LootContextParamSets.BLOCK))
                .recipe(BBLLightsRecipes::new);
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.addProvider(BBLLightsModelProvider::new);
        event.addProvider(BBLLightsLangProvider::new);
        event.addProvider(output -> new BBLLightsBlockTagsProvider(output, event.registries()));
    }
}
