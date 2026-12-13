package com.autovw.moreconcrete.neoforge.datagen;

import com.autovw.moreconcrete.common.MoreConcrete;
import com.autovw.moreconcrete.neoforge.datagen.providers.ModModelProvider;
import com.autovw.moreconcrete.neoforge.datagen.providers.ModBlockTagsProvider;
import com.autovw.moreconcrete.neoforge.datagen.providers.ModLootTableProvider;
import com.autovw.moreconcrete.neoforge.datagen.providers.ModRecipeProvider;
import net.minecraft.core.registries.Registries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

import static com.autovw.moreconcrete.common.MoreConcrete.MOD_ID;

/**
 * @author Autovw
 */
@EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
public class ModDataGenerator
{
    private ModDataGenerator()
    {
    }

    @SuppressWarnings("unused")
    @SubscribeEvent
    public static void onGatherData(final GatherDataEvent.Client event)
    {
        event.addProvider(ModBlockTagsProvider::new);
        event.addProvider(ModModelProvider::new);
    }

    @SubscribeEvent
    public static void onGatherDataRegistryEntries(final GatherDataRegistryEntriesEvent event)
    {
        event.gatherFor(MoreConcrete.MOD_ID)
                .add(Registries.LOOT_TABLE, ModLootTableProvider.create())
                .add(ModRecipeProvider.create());
    }
}
