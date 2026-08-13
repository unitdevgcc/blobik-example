package dev.blobik.example.registration;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.neoforge.registries.DeferredHolder;

/**
 * displayItems вызывается лениво(lazy-load, почитай), поэтому тут можно ссылаться на DeferredItem до регистрации.
 */
public final class ModCreativeTabs {
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> BLOBIK_TAB =
            Registration.CREATIVE_MODE_TABS.register("blobik_tab",
                    () -> CreativeModeTab.builder()
                            .title(Component.translatable("itemGroup.blobik_example"))
                            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                            .icon(() -> ModItems.RUBY.get().getDefaultInstance())
                            .displayItems((parameters, output) -> {
                                output.accept(ModItems.RUBY);
                                output.accept(ModItems.RUBY_APPLE);
                                output.accept(ModItems.RUBY_ORE_ITEM);
                                output.accept(ModItems.RUBY_BLOCK_ITEM);
                                output.accept(ModItems.RUBY_STAIRS_ITEM);
                                output.accept(ModItems.RUBY_SLAB_ITEM);
                                output.accept(ModItems.RUBY_WALL_ITEM);
                                output.accept(ModItems.RUBY_CHEST_ITEM);
                                output.accept(ModItems.TEST_STONE_ITEM);
                                output.accept(ModItems.CUSTOM_BLOCK_ITEM);
                                output.accept(ModTools.RUBY_PICKAXE);
                                output.accept(ModTools.RUBY_SWORD);
                                output.accept(ModTools.RUBY_AXE);
                                output.accept(ModArmor.RUBY_HELMET);
                                output.accept(ModArmor.RUBY_CHESTPLATE);
                                output.accept(ModArmor.RUBY_LEGGINGS);
                                output.accept(ModArmor.RUBY_BOOTS);
                                output.accept(ModItems.TEST_TELEPORT);
                                output.accept(ModItems.RUBY_STAFF);
                            })
                            .build());

    private ModCreativeTabs() {
    }
}
