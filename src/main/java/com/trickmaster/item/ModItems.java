package com.trickmaster.item;

import com.trickmaster.TrickMasterMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;

public class ModItems {
	public static Item register(Item item, String id) {
		ResourceLocation itemID = ResourceLocation.fromNamespaceAndPath(TrickMasterMod.MOD_ID, id);
		Item registeredItem = Registry.register(BuiltInRegistries.ITEM, itemID, item);
		return registeredItem;
	}

	public static final Item TRICK_SWORD = register(
			new SwordItem(TrickToolMaterial.INSTANCE, new Item.Properties()
					.fireResistant()
					.attributes(SwordItem.createAttributes(TrickToolMaterial.INSTANCE, 3, -2.4F))),
			"trick_sword"
	);

	public static void initialize() {
		// Add the Trick Sword to the Combat creative tab.
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT)
				.register((itemGroup) -> itemGroup.accept(ModItems.TRICK_SWORD));
	}
}
