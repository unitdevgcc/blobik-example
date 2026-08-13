package dev.blobik.example.registration;

import dev.blobik.example.menu.RubyChestMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.neoforge.registries.DeferredHolder;

// MenuType хранит фабрику (id, Inventory) -> меню, она используется на клиенте при открытии из пакета
public final class ModMenuTypes {
    public static final DeferredHolder<MenuType<?>, MenuType<RubyChestMenu>> RUBY_CHEST =
            Registration.MENUS.register("ruby_chest",
                    () -> new MenuType<>(RubyChestMenu::new, FeatureFlags.VANILLA_SET));

    private ModMenuTypes() {
    }
}
