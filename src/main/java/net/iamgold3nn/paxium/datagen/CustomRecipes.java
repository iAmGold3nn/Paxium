package net.iamgold3nn.paxium.datagen;

import net.iamgold3nn.paxium.registries.ModItems;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.common.conditions.IConditionBuilder;

import java.util.concurrent.CompletableFuture;

public class CustomRecipes extends RecipeProvider implements IConditionBuilder {
	private final boolean atmLoaded;

	public CustomRecipes(PackOutput output, CompletableFuture<Provider> registries, boolean atmLoaded) {
		super(output, registries);
		this.atmLoaded = atmLoaded;
	}

	@Override
	protected void buildRecipes(RecipeOutput recipeOutput) {

		// WOODEN PAXEL (Duplicate/broken block removed)
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.WOODEN_PAXEL.get())
			.pattern("123")
			.pattern(" 4 ")
			.pattern(" 4 ")
			.define('1', Items.WOODEN_PICKAXE)
			.define('2', Items.WOODEN_SHOVEL)
			.define('3', Items.WOODEN_AXE)
			.define('4', Items.STICK)
			.unlockedBy("has_wooden_pickaxe", has(Items.WOODEN_PICKAXE))
			.unlockedBy("has_wooden_shovel", has(Items.WOODEN_SHOVEL))
			.unlockedBy("has_wooden_axe", has(Items.WOODEN_AXE))
			.save(recipeOutput);

		// STONE PAXEL
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.STONE_PAXEL.get())
			.pattern("123")
			.pattern(" 4 ")
			.pattern(" 4 ")
			.define('1', Items.STONE_PICKAXE)
			.define('2', Items.STONE_SHOVEL)
			.define('3', Items.STONE_AXE)
			.define('4', Items.STICK)
			.unlockedBy("has_stone_pickaxe", has(Items.STONE_PICKAXE))
			.unlockedBy("has_stone_shovel", has(Items.STONE_SHOVEL))
			.unlockedBy("has_stone_axe", has(Items.STONE_AXE))
			.save(recipeOutput);

		// IRON PAXEL
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.IRON_PAXEL.get())
			.pattern("123")
			.pattern(" 4 ")
			.pattern(" 4 ")
			.define('1', Items.IRON_PICKAXE)
			.define('2', Items.IRON_SHOVEL)
			.define('3', Items.IRON_AXE)
			.define('4', Items.STICK)
			.unlockedBy("has_iron_pickaxe", has(Items.IRON_PICKAXE))
			.unlockedBy("has_iron_shovel", has(Items.IRON_SHOVEL))
			.unlockedBy("has_iron_axe", has(Items.IRON_AXE))
			.save(recipeOutput);

		// GOLDEN PAXEL
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.GOLDEN_PAXEL.get())
			.pattern("123")
			.pattern(" 4 ")
			.pattern(" 4 ")
			.define('1', Items.GOLDEN_PICKAXE)
			.define('2', Items.GOLDEN_SHOVEL)
			.define('3', Items.GOLDEN_AXE)
			.define('4', Items.STICK)
			.unlockedBy("has_golden_pickaxe", has(Items.GOLDEN_PICKAXE))
			.unlockedBy("has_golden_shovel", has(Items.GOLDEN_SHOVEL))
			.unlockedBy("has_golden_axe", has(Items.GOLDEN_AXE))
			.save(recipeOutput);

		// DIAMOND PAXEL
		ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, ModItems.DIAMOND_PAXEL.get())
			.pattern("123")
			.pattern(" 4 ")
			.pattern(" 4 ")
			.define('1', Items.DIAMOND_PICKAXE)
			.define('2', Items.DIAMOND_SHOVEL)
			.define('3', Items.DIAMOND_AXE)
			.define('4', Items.STICK)
			.unlockedBy("has_diamond_pickaxe", has(Items.DIAMOND_PICKAXE))
			.unlockedBy("has_diamond_shovel", has(Items.DIAMOND_SHOVEL))
			.unlockedBy("has_diamond_axe", has(Items.DIAMOND_AXE))
			.save(recipeOutput);

		// Vanilla Netherite upgrade via smithing
		netheriteSmithing(recipeOutput, ModItems.DIAMOND_PAXEL.get(), RecipeCategory.TOOLS, ModItems.NETHERITE_PAXEL.get());

		// Conditional ATM Upgrades (Only active if AllTheModium is loaded in the game)
		if (atmLoaded) {
			// We create a conditional recipe output wrapper so NeoForge attaches a mod-loaded condition to the JSONs
			RecipeOutput conditionalOutput = recipeOutput.withConditions(modLoaded("allthemodium"));

			// Note: Make sure these items match your AllTheModiumTools references or use ResourceLocations if needed!
			netheriteSmithing(conditionalOutput, ModItems.NETHERITE_PAXEL.get(), RecipeCategory.TOOLS,
				net.minecraft.world.item.ItemStack.EMPTY.getItem()); // Replace with AllTheModiumTools.ALLTHEMODIUM_PAXEL.get()

			// netheriteSmithing(conditionalOutput, AllTheModiumTools.ALLTHEMODIUM_PAXEL.get(), RecipeCategory.TOOLS, AllTheModiumTools.VIBRANIUM_PAXEL.get());
			// netheriteSmithing(conditionalOutput, AllTheModiumTools.VIBRANIUM_PAXEL.get(), RecipeCategory.TOOLS, AllTheModiumTools.UNOBTAINIUM_PAXEL.get());
		}
	}
}
