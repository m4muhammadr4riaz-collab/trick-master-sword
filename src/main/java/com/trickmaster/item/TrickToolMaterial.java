package com.trickmaster.item;

import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;

/**
 * Tool material for the Trick Sword.
 * Stronger than Netherite: total attack damage 12 (SwordItem adds a base of 3
 * on top of the material bonus, plus the player's base 1 damage:
 * 1 + 3 + 8 = 12). Durability 2031, same as Netherite.
 */
public class TrickToolMaterial implements Tier {
	public static final TrickToolMaterial INSTANCE = new TrickToolMaterial();

	@Override
	public int getUses() {
		return 2031;
	}

	@Override
	public float getSpeed() {
		return 9.0F;
	}

	@Override
	public float getAttackDamageBonus() {
		return 8.0F;
	}

	@Override
	public TagKey<Block> getIncorrectBlocksForDrops() {
		return BlockTags.INCORRECT_FOR_NETHERITE_TOOL;
	}

	@Override
	public int getEnchantmentValue() {
		return 15;
	}

	@Override
	public Ingredient getRepairIngredient() {
		return Ingredient.of(Items.NETHERITE_INGOT);
	}
}
