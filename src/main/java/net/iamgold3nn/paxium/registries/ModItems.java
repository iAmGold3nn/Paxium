package net.iamgold3nn.paxium.registries;

//import com.thevortex.allthemodium.material.ATMTier;

import net.iamgold3nn.paxium.Paxium;
import net.iamgold3nn.paxium.compat.AllTheModiumTools;
import net.iamgold3nn.paxium.item.PaxelItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Item.Properties;
import net.minecraft.world.item.Tiers;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static DeferredRegister.Items ITEMS = DeferredRegister.createItems(Paxium.MOD_ID);

    // Paxels
    public static final DeferredItem<PaxelItem> WOODEN_PAXEL = ITEMS.register("wooden_paxel",
            () -> new PaxelItem(Tiers.WOOD, 6.0f, -3.2f, new Item.Properties()));
    public static final DeferredItem<PaxelItem> STONE_PAXEL = ITEMS.register("stone_paxel",
            () -> new PaxelItem(Tiers.STONE, 7.0f, -3.2f, new Properties()));
    public static final DeferredItem<PaxelItem> IRON_PAXEL = ITEMS.register("iron_paxel",
            () -> new PaxelItem(Tiers.IRON, 6.0f, -3.0f, new Item.Properties()));
    public static final DeferredItem<PaxelItem> GOLDEN_PAXEL = ITEMS.register("golden_paxel",
            () -> new PaxelItem(Tiers.GOLD, 6.0f, -3.1f, new Item.Properties()));
    public static final DeferredItem<PaxelItem> DIAMOND_PAXEL = ITEMS.register("diamond_paxel",
            () -> new PaxelItem(Tiers.DIAMOND, 5.0f, -3.0f, new Item.Properties()));
    public static final DeferredItem<PaxelItem> NETHERITE_PAXEL = ITEMS.register("netherite_paxel",
            () -> new PaxelItem(Tiers.NETHERITE, 5.0f, -3.0f, new Item.Properties().fireResistant()));

    // ATM Paxels (im trying to make a optional atm compat)

	//public static final DeferredItem<Item> ALLTHEMODIUM_PAXEL = ModItems.ITEMS.register("allthemodium_paxel",
	//	() -> new PaxelItem(ATMTier.ALLTHEMODIUM, 8.0F, -3.1F, new Item.Properties().component(DataComponents.UNBREAKABLE, new Unbreakable(true)).stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
	//public static final DeferredItem<Item> VIBRANIUM_PAXEL = ModItems.ITEMS.register("vibranium_paxel",
	//	() -> new PaxelItem(ATMTier.VIBRANIUM, 11.0F, -3.1F, new Item.Properties().component(DataComponents.UNBREAKABLE, new Unbreakable(true)).stacksTo(1).fireResistant().rarity(Rarity.EPIC)));
	//public static final DeferredItem<Item> UNOBTAINIUM_PAXEL = ModItems.ITEMS.register("unobtainium_paxel",
	//	() -> new PaxelItem(ATMTier.UNOBTAINIUM, 16.0F, -3.1F, new Item.Properties().component(DataComponents.UNBREAKABLE, new Unbreakable(true)).stacksTo(1).fireResistant().rarity(Rarity.EPIC)));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
        eventBus.addListener(ModItems::addCreative);
    }

    private static void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.accept(ModItems.WOODEN_PAXEL);
            event.accept(ModItems.STONE_PAXEL);
            event.accept(ModItems.IRON_PAXEL);
            event.accept(ModItems.GOLDEN_PAXEL);
            event.accept(ModItems.DIAMOND_PAXEL);
            event.accept(ModItems.NETHERITE_PAXEL);

			if (ModList.get().isLoaded("allthemodium")) {
				event.accept(AllTheModiumTools.ALLTHEMODIUM_PAXEL.get());
				event.accept(AllTheModiumTools.VIBRANIUM_PAXEL.get());
				event.accept(AllTheModiumTools.UNOBTAINIUM_PAXEL.get());
			}
        }
    }
}
