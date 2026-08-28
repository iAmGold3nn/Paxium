package net.iamgold3nn.paxium.registries;

import net.iamgold3nn.paxium.Paxium;
import net.iamgold3nn.paxium.compat.AllTheModiumTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.item.CreativeModeTab;

import java.util.function.Supplier;


public class ModCreativeModeTabs {
	public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
		DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Paxium.MOD_ID);

	public static final Supplier<CreativeModeTab> PAXELS_TOOLS_TAB = CREATIVE_MODE_TAB.register("paxels_tools_tab",
		() -> CreativeModeTab.builder().icon(() -> new ItemStack(
				ModList.get().isLoaded("allthemodium")
					? AllTheModiumTools.UNOBTAINIUM_PAXEL.get()
					: ModItems.IRON_PAXEL.get()
			))

			.title(Component.translatable("creativetab.paxium.paxels_tools"))
			.displayItems((itemDisplayParameters, output) -> {
				output.accept(ModItems.WOODEN_PAXEL);
				output.accept(ModItems.STONE_PAXEL);
				output.accept(ModItems.IRON_PAXEL);
				output.accept(ModItems.GOLDEN_PAXEL);
				output.accept(ModItems.DIAMOND_PAXEL);
				output.accept(ModItems.NETHERITE_PAXEL);

				// atm (this is the cause btw)
				if (ModList.get().isLoaded("allthemodium")) {
					output.accept(AllTheModiumTools.ALLTHEMODIUM_PAXEL);
					output.accept(AllTheModiumTools.VIBRANIUM_PAXEL);
					output.accept(AllTheModiumTools.UNOBTAINIUM_PAXEL);
				}

			})

			.build());

	public static void register(IEventBus eventBus) {
		CREATIVE_MODE_TAB.register(eventBus);
	}
}
