package dev.blobik.example.registration;

import java.util.List;
import java.util.Map;

import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.registries.DeferredItem;

// в 1.21.1 материал брони — record: защита по типам, прочность из durability по типу,
// текстуры рендера лежат в assets/<modid>/textures/models/armor/<layer>_1/2.png
public final class ModArmor {
    public static final ArmorMaterial RUBY_MATERIAL = new ArmorMaterial(
            Map.of(
                    ArmorItem.Type.BOOTS, 3,
                    ArmorItem.Type.LEGGINGS, 6,
                    ArmorItem.Type.CHESTPLATE, 7,
                    ArmorItem.Type.HELMET, 3,
                    ArmorItem.Type.BODY, 9
            ),
            35, // множитель прочности (прочность = множитель * durability типа)
            ModSounds.RUBY_EQUIP, // звук надевания
            () -> Ingredient.of(ModTags.REPAIRS_RUBY),
            List.of(new ArmorMaterial.Layer(
                    ResourceLocation.fromNamespaceAndPath("blobik_example", "ruby"))),
            1.0F, // toughness
            0.0F  // knockback resistance
    );

    public static final DeferredItem<Item> RUBY_HELMET = Registration.ITEMS.registerItem("ruby_helmet",
            p -> new ArmorItem(Holder.direct(RUBY_MATERIAL), ArmorItem.Type.HELMET, p));
    public static final DeferredItem<Item> RUBY_CHESTPLATE = Registration.ITEMS.registerItem("ruby_chestplate",
            p -> new ArmorItem(Holder.direct(RUBY_MATERIAL), ArmorItem.Type.CHESTPLATE, p));
    public static final DeferredItem<Item> RUBY_LEGGINGS = Registration.ITEMS.registerItem("ruby_leggings",
            p -> new ArmorItem(Holder.direct(RUBY_MATERIAL), ArmorItem.Type.LEGGINGS, p));
    public static final DeferredItem<Item> RUBY_BOOTS = Registration.ITEMS.registerItem("ruby_boots",
            p -> new ArmorItem(Holder.direct(RUBY_MATERIAL), ArmorItem.Type.BOOTS, p));

    private ModArmor() {
    }
}
