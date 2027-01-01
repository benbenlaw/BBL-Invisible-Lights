package com.benbenlaw.bbllights.data;

import com.benbenlaw.bbllights.block.BBLLightsBlocks;
import com.benbenlaw.bbllights.item.BBLLightsItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import net.neoforged.neoforge.common.Tags;

public class BBLLightsRecipes extends RecipeProvider {

    public BBLLightsRecipes(BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        super(recipes, advancements);
    }

    @Override
    protected void buildRecipes() {

        // Invisible Light Spreader
        shaped(RecipeCategory.MISC, BBLLightsBlocks.INVISIBLE_LIGHT_SPREADER.get())
                .pattern("GIG")
                .pattern("ILI")
                .pattern("GIG")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('G', Tags.Items.INGOTS_GOLD)
                .define('L', BBLLightsItems.INVISIBLE_LIGHT.get())
                .group("invisible_light")
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);

        // Invisible Light
        shapeless(RecipeCategory.MISC, BBLLightsItems.INVISIBLE_LIGHT.get(), 2)
                .requires(Items.TORCH)
                .group("invisible_light")
                .unlockedBy("has_torch", has(Items.TORCH))
                .save(output);

        // Iron Invisible Light Placer
        shaped(RecipeCategory.MISC, BBLLightsItems.IRON_INVISIBLE_LIGHT_PLACER.get())
                .pattern(" C ")
                .pattern("ILI")
                .pattern(" I ")
                .define('I', Tags.Items.INGOTS_IRON)
                .define('C', Tags.BlockItems.STORAGE_BLOCKS_COAL.item())
                .define('L', BBLLightsItems.INVISIBLE_LIGHT.get())
                .group("invisible_light")
                .unlockedBy("has_iron_ingot", has(Items.IRON_INGOT))
                .save(output);

        // Diamond Invisible Light Placer
        shaped(RecipeCategory.MISC, BBLLightsItems.DIAMOND_INVISIBLE_LIGHT_PLACER.get())
                .pattern(" C ")
                .pattern("DID")
                .pattern(" D ")
                .define('D', Tags.Items.GEMS_DIAMOND)
                .define('C', Tags.BlockItems.STORAGE_BLOCKS_COAL.item())
                .define('I', BBLLightsItems.IRON_INVISIBLE_LIGHT_PLACER.get())
                .group("invisible_light")
                .unlockedBy("has_diamond", has(Items.DIAMOND))
                .save(output);

        // Netherite Invisible Light Placer
        netheriteSmithing(BBLLightsItems.DIAMOND_INVISIBLE_LIGHT_PLACER.get(), RecipeCategory.MISC, BBLLightsItems.NETHERITE_INVISIBLE_LIGHT_PLACER.get()  );
    }
}