package dev.blobik.example.datagen.provider;

import dev.blobik.example.registration.ModArmor;
import dev.blobik.example.registration.ModItems;
import dev.blobik.example.registration.ModTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class ModItemModelProvider extends ItemModelProvider {
    public ModItemModelProvider(PackOutput output, String modid, ExistingFileHelper existingFileHelper) {
        super(output, modid, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        this.basicItem(ModItems.RUBY.get());
        this.basicItem(ModItems.RUBY_APPLE.get());
        this.basicItem(ModItems.TEST_TELEPORT.get());
        this.handheldItem(ModItems.RUBY_STAFF.get());
        this.handheldItem(ModTools.RUBY_PICKAXE.get());
        this.handheldItem(ModTools.RUBY_SWORD.get());
        this.handheldItem(ModTools.RUBY_AXE.get());
        this.basicItem(ModArmor.RUBY_HELMET.get());
        this.basicItem(ModArmor.RUBY_CHESTPLATE.get());
        this.basicItem(ModArmor.RUBY_LEGGINGS.get());
        this.basicItem(ModArmor.RUBY_BOOTS.get());
    }
}
