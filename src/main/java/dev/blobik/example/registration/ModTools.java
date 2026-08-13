package dev.blobik.example.registration;

import net.minecraft.tags.TagKey;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredItem;

// в 1.21.1 инструменты строятся из Tier + готовых классов Pickaxe/Sword/Axe
public final class ModTools {
    // кастомный материал: прочнее алмаза, скорость как у золота, чинится рубином
    public static final Tier RUBY = new Tier() {
        @Override
        public int getUses() {
            return 1200;
        }

        @Override
        public float getSpeed() {
            return 7.5F;
        }

        @Override
        public float getAttackDamageBonus() {
            return 2.5F;
        }

        @Override
        public TagKey<Block> getIncorrectBlocksForDrops() {
            return ModTags.INCORRECT_FOR_RUBY_TOOL;
        }

        @Override
        public int getEnchantmentValue() {
            return 15;
        }

        @Override
        public Ingredient getRepairIngredient() {
            return Ingredient.of(ModTags.REPAIRS_RUBY);
        }
    };

    public static final DeferredItem<Item> RUBY_PICKAXE = Registration.ITEMS.registerItem("ruby_pickaxe",
            p -> new PickaxeItem(RUBY, p.attributes(PickaxeItem.createAttributes(RUBY, 1.0F, -2.8F))));
    public static final DeferredItem<Item> RUBY_SWORD = Registration.ITEMS.registerItem("ruby_sword",
            p -> new SwordItem(RUBY, p.attributes(SwordItem.createAttributes(RUBY, 3, -2.4F))));
    public static final DeferredItem<Item> RUBY_AXE = Registration.ITEMS.registerItem("ruby_axe",
            p -> new AxeItem(RUBY, p.attributes(AxeItem.createAttributes(RUBY, 6.0F, -3.2F))));

    private ModTools() {
    }
}
