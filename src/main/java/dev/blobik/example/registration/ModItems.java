package dev.blobik.example.registration;

import dev.blobik.example.item.RubyStaff;
import dev.blobik.example.item.TeleportItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModItems {
    public static final DeferredItem<Item> RUBY = Registration.ITEMS.registerSimpleItem("ruby");

    public static final DeferredItem<BlockItem> RUBY_ORE_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_ore", ModBlocks.RUBY_ORE);
    public static final DeferredItem<BlockItem> RUBY_BLOCK_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_block", ModBlocks.RUBY_BLOCK);
    public static final DeferredItem<BlockItem> TEST_STONE_ITEM = Registration.ITEMS.registerSimpleBlockItem("test_stone", ModBlocks.TEST_STONE);
    public static final DeferredItem<BlockItem> CUSTOM_BLOCK_ITEM = Registration.ITEMS.registerSimpleBlockItem("custom_block", ModBlocks.CUSTOM_BLOCK);
    public static final DeferredItem<BlockItem> RUBY_CHEST_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_chest", ModBlocks.RUBY_CHEST);
    public static final DeferredItem<BlockItem> RUBY_STAIRS_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_stairs", ModBlocks.RUBY_STAIRS);
    public static final DeferredItem<BlockItem> RUBY_SLAB_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_slab", ModBlocks.RUBY_SLAB);
    public static final DeferredItem<BlockItem> RUBY_WALL_ITEM = Registration.ITEMS.registerSimpleBlockItem("ruby_wall", ModBlocks.RUBY_WALL);

    public static final DeferredItem<Item> RUBY_APPLE = Registration.ITEMS.registerItem("ruby_apple",
            p -> new Item(p.food(new FoodProperties.Builder().nutrition(4).saturationModifier(0.6F)
                    .alwaysEdible().build())));

    public static final DeferredItem<Item> TEST_TELEPORT = Registration.ITEMS.registerItem("test_teleport",
            TeleportItem::new);

    public static final DeferredItem<Item> RUBY_STAFF = Registration.ITEMS.registerItem("ruby_staff",
            p -> new RubyStaff(p.durability(500)));

    private ModItems() {
    }
}
