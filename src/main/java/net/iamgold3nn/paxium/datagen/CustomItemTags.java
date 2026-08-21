package net.iamgold3nn.paxium.datagen;

import net.iamgold3nn.paxium.Paxium;
import net.iamgold3nn.paxium.compat.AllTheModiumTools;
import net.iamgold3nn.paxium.registries.ModItems;
import net.iamgold3nn.paxium.util.ModTags;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CustomItemTags extends ItemTagsProvider {

	// Removed the atmLoaded boolean entirely since Datagen should always output the same JSONs
	public CustomItemTags(PackOutput output, CompletableFuture<Provider> lookupProvider,
						  CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, blockTags, Paxium.MOD_ID, existingFileHelper);
	}

	@Override
	protected void addTags(HolderLookup.Provider provider) {

		// 1. Core Paxel Tag
		tag(ModTags.Items.PAXELS)
			.add(
				ModItems.WOODEN_PAXEL.get(),
				ModItems.STONE_PAXEL.get(),
				ModItems.IRON_PAXEL.get(),
				ModItems.GOLDEN_PAXEL.get(),
				ModItems.DIAMOND_PAXEL.get(),
				ModItems.NETHERITE_PAXEL.get()
			)
			// Using ResourceLocations dynamically so your datagen doesn't require ATM to compile/run
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "allthemodium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "vibranium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "unobtainium_paxel"));

		// 2. Enchantment & Tool Tags (Ensure vanilla stuff stays unbroken!)
		// Make sure to mirror the optional setup for your vanilla enchantment overlays here
		tag(ItemTags.MINING_ENCHANTABLE)
			.add(
				ModItems.WOODEN_PAXEL.get(),
				ModItems.STONE_PAXEL.get(),
				ModItems.IRON_PAXEL.get(),
				ModItems.GOLDEN_PAXEL.get(),
				ModItems.DIAMOND_PAXEL.get(),
				ModItems.NETHERITE_PAXEL.get()
			)
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "allthemodium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "vibranium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "unobtainium_paxel"));

		tag(ItemTags.DURABILITY_ENCHANTABLE)
			.add(
				ModItems.WOODEN_PAXEL.get(),
				ModItems.STONE_PAXEL.get(),
				ModItems.IRON_PAXEL.get(),
				ModItems.GOLDEN_PAXEL.get(),
				ModItems.DIAMOND_PAXEL.get(),
				ModItems.NETHERITE_PAXEL.get()
			)
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "allthemodium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "vibranium_paxel"))
			.addOptional(ResourceLocation.fromNamespaceAndPath("allthemodium", "unobtainium_paxel"));
	}
}
