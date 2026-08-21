package net.iamgold3nn.paxium.datagen;

import net.iamgold3nn.paxium.Paxium;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = Paxium.MOD_ID, bus = EventBusSubscriber.Bus.MOD)
public class DataGenerators {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput packOutput = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

		boolean atmLoaded = net.neoforged.fml.ModList.get().isLoaded("allthemodium");

        generator.addProvider(event.includeServer(), new CustomRecipes(packOutput, lookupProvider, atmLoaded));

        BlockTagsProvider blockTagsProvider = new CustomBlockTags(packOutput, lookupProvider, existingFileHelper);
        generator.addProvider(event.includeServer(), blockTagsProvider);
        generator.addProvider(event.includeServer(), new CustomItemTags(packOutput, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));

        generator.addProvider(event.includeServer(), new CustomDataMaps(packOutput, lookupProvider, atmLoaded));

        generator.addProvider(event.includeClient(), new CustomItemModels(packOutput, existingFileHelper, atmLoaded));
    }
}
