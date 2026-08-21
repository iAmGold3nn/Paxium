package net.iamgold3nn.paxium.datagen;

import net.iamgold3nn.paxium.registries.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.FurnaceFuel;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;

import java.util.concurrent.CompletableFuture;

public class CustomDataMaps extends DataMapProvider {
	private final boolean atmLoaded;

	protected CustomDataMaps(PackOutput packOutput, CompletableFuture<Provider> lookupProvider, boolean atmLoaded) {
        super(packOutput, lookupProvider);
		this.atmLoaded = atmLoaded;
    }

    @Override
    protected void gather(HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.FURNACE_FUELS)
                .add(ModItems.WOODEN_PAXEL.getId(), new FurnaceFuel(200), false);
    }
}
