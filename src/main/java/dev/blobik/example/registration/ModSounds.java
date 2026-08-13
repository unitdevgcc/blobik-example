package dev.blobik.example.registration;

import dev.blobik.example.BlobikExample;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

// маппинг события на файл объявлен в assets/<modid>/sounds.json
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(Registries.SOUND_EVENT, BlobikExample.MODID);

    // Звук надевания рубиновой брони.
    public static final DeferredHolder<SoundEvent, SoundEvent> RUBY_EQUIP = SOUNDS.register("ruby_equip",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(BlobikExample.MODID, "ruby_equip")));

    private ModSounds() {
    }
}
