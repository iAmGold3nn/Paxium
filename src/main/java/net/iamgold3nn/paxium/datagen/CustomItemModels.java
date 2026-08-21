package net.iamgold3nn.paxium.datagen;

import net.iamgold3nn.paxium.Paxium;
import net.iamgold3nn.paxium.registries.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredItem;

public class CustomItemModels extends ItemModelProvider {
	private final boolean atmLoaded;

	public CustomItemModels(PackOutput output, ExistingFileHelper existingFileHelper, boolean atmLoaded) {
        super(output, Paxium.MOD_ID, existingFileHelper);
		this.atmLoaded = atmLoaded;
    }

    @Override
    protected void registerModels() {
        handheldItem(ModItems.WOODEN_PAXEL);
        handheldItem(ModItems.STONE_PAXEL);
        handheldItem(ModItems.IRON_PAXEL);
        handheldItem(ModItems.GOLDEN_PAXEL);
        handheldItem(ModItems.DIAMOND_PAXEL);
        handheldItem(ModItems.NETHERITE_PAXEL);
		//handheldItem(ModItems.ALLTHEMODIUM_PAXEL);
		//handheldItem(ModItems.VIBRANIUM_PAXEL);
		//handheldItem(ModItems.UNOBTAINIUM_PAXEL);

    }

    private ItemModelBuilder handheldItem(DeferredItem<?> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Paxium.MOD_ID,"item/" + item.getId().getPath()));
    }
}
