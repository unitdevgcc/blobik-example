package dev.blobik.example;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import dev.blobik.example.registration.ModArmor;
import dev.blobik.example.registration.ModBlockEntities;
import dev.blobik.example.registration.ModBlocks;
import dev.blobik.example.registration.ModCreativeTabs;
import dev.blobik.example.registration.ModItems;
import dev.blobik.example.registration.ModMenuTypes;
import dev.blobik.example.registration.ModSounds;
import dev.blobik.example.registration.ModTools;
import dev.blobik.example.registration.Registration;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(BlobikExample.MODID)
public class BlobikExample {
    public static final String MODID = "blobik_example";
    public static final Logger LOGGER = LogUtils.getLogger();

    public BlobikExample(IEventBus modEventBus, ModContainer modContainer) {
        Registration.BLOCKS.register(modEventBus);
        Registration.ITEMS.register(modEventBus);
        Registration.CREATIVE_MODE_TABS.register(modEventBus);
        Registration.BLOCK_ENTITIES.register(modEventBus);
        Registration.MENUS.register(modEventBus);
        ModSounds.SOUNDS.register(modEventBus);

        // обращение к entries форсирует инициализацию классов-регистраторов до RegisterEvent
        ModBlocks.RUBY_ORE.getId();
        ModItems.RUBY.getId();
        ModTools.RUBY_PICKAXE.getId();
        ModArmor.RUBY_HELMET.getId();
        ModSounds.RUBY_EQUIP.getId();
        ModCreativeTabs.BLOBIK_TAB.getId();
        ModBlockEntities.RUBY_CHEST.getId();
        ModMenuTypes.RUBY_CHEST.getId();
    }
}
