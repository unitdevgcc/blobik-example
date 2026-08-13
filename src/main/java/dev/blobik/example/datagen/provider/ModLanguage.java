package dev.blobik.example.datagen.provider;

import dev.blobik.example.registration.ModArmor;
import dev.blobik.example.registration.ModItems;
import dev.blobik.example.registration.ModTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class ModLanguage extends LanguageProvider {
    public ModLanguage(PackOutput output, String modid, String locale) {
        super(output, modid, locale);
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.blobik_example", "Blobik Example");
        add(ModItems.RUBY.get(), "Рубин");
        add(ModItems.RUBY_APPLE.get(), "Рубиновое яблоко");
        add(ModItems.RUBY_ORE_ITEM.get(), "Рубиновая руда");
        add(ModItems.RUBY_BLOCK_ITEM.get(), "Рубиновый блок");
        add(ModItems.TEST_STONE_ITEM.get(), "Тестовый камень");
        add(ModItems.CUSTOM_BLOCK_ITEM.get(), "Кастомный блок");
        add(ModItems.RUBY_CHEST_ITEM.get(), "Рубиновый сундук");
        add(ModItems.RUBY_STAIRS_ITEM.get(), "Рубиновая лестница");
        add(ModItems.RUBY_SLAB_ITEM.get(), "Рубиновая плита");
        add(ModItems.RUBY_WALL_ITEM.get(), "Рубиновая стена");
        add(ModItems.TEST_TELEPORT.get(), "Телепортёр измерения");
        add(ModItems.RUBY_STAFF.get(), "Рубиновый посох");
        add("container.blobik_example.ruby_chest", "Рубиновый сундук");
        add(ModTools.RUBY_PICKAXE.get(), "Рубиновая кирка");
        add(ModTools.RUBY_SWORD.get(), "Рубиновый меч");
        add(ModTools.RUBY_AXE.get(), "Рубиновый топор");
        add(ModArmor.RUBY_HELMET.get(), "Рубиновый шлем");
        add(ModArmor.RUBY_CHESTPLATE.get(), "Рубиновый нагрудник");
        add(ModArmor.RUBY_LEGGINGS.get(), "Рубиновые поножи");
        add(ModArmor.RUBY_BOOTS.get(), "Рубиновые ботинки");
    }
}
