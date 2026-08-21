package net.iamgold3nn.paxium.compat;


import net.iamgold3nn.paxium.item.PaxelItem;
import net.iamgold3nn.paxium.registries.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.component.Unbreakable;
import net.neoforged.neoforge.registries.DeferredItem;
import com.thevortex.allthemodium.material.ATMTier;


public class AllTheModiumTools
{

	public static final DeferredItem<Item> ALLTHEMODIUM_PAXEL =
		ModItems.ITEMS.register("allthemodium_paxel",
			() -> new PaxelItem(
				ATMTier.ALLTHEMODIUM,
				8.0F,
				-3.1F,
				new Item.Properties()
					.component(DataComponents.UNBREAKABLE, new Unbreakable(true))
					.stacksTo(1)
					.fireResistant()
					.rarity(Rarity.EPIC)));

	public static final DeferredItem<Item> VIBRANIUM_PAXEL =
		ModItems.ITEMS.register("vibranium_paxel",
			() -> new PaxelItem(
				ATMTier.VIBRANIUM,
				11.0F,
				-3.1F,
				new Item.Properties()
					.component(DataComponents.UNBREAKABLE, new Unbreakable(true))
					.stacksTo(1)
					.fireResistant()
					.rarity(Rarity.EPIC)));

	public static final DeferredItem<Item> UNOBTAINIUM_PAXEL =
		ModItems.ITEMS.register("unobtainium_paxel",
			() -> new PaxelItem(
				ATMTier.UNOBTAINIUM,
				16.0F,
				-3.1F,
				new Item.Properties()
					.component(DataComponents.UNBREAKABLE, new Unbreakable(true))
					.stacksTo(1)
					.fireResistant()
					.rarity(Rarity.EPIC)));

	public static void init() {
		// intentionally empty
	}
 }

