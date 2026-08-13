package dev.blobik.example.registration;

import dev.blobik.example.BlobikExample;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    // пустой incorrect-тег = рубиновая кирка добывает любые блоки
    public static final TagKey<Block> INCORRECT_FOR_RUBY_TOOL = block("incorrect_for_ruby_tool");
    // чем чинят рубиновые инструменты и броню (в тег добавлен сам рубин)
    public static final TagKey<Item> REPAIRS_RUBY = item("repairs_ruby");

    private ModTags() {
    }

    private static TagKey<Block> block(String path) {
        return TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, path));
    }

    private static TagKey<Item> item(String path) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, path));
    }
}
