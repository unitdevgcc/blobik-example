package dev.blobik.example;

import dev.blobik.example.client.screen.RubyChestScreen;
import dev.blobik.example.registration.ModMenuTypes;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

// только клиент: на выделенном сервере класс не загружается
@Mod(value = BlobikExample.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = BlobikExample.MODID, value = Dist.CLIENT)
public class BlobikExampleClient {
    @SubscribeEvent
    static void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenuTypes.RUBY_CHEST.get(), RubyChestScreen::new);
    }
}
