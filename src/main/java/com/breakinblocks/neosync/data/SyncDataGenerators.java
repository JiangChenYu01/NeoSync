package com.breakinblocks.neosync.data;

import com.breakinblocks.neosync.NeoSync;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = NeoSync.MOD_ID)
public final class SyncDataGenerators {
    private SyncDataGenerators() {}

    // 26.3: registry-backed data (recipes, advancements, loot tables) is
    // gathered through a dedicated event as SingleRegistryBootstrap providers.
    @SubscribeEvent
    public static void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(net.minecraft.core.registries.Registries.DAMAGE_TYPE, SyncDatapackProvider.DAMAGE_BOOTSTRAP)
                .recipe(SyncRecipeProvider::new)
                .advancement(SyncAdvancementProvider::new)
                .lootTable(
                        new net.minecraft.data.loot.LootTableProvider.SubProviderEntry(
                                SyncBlockLootSubProvider::new, LootContextParamSets.BLOCK));
    }

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        event.createProvider((output, lookup) -> new SyncBlockTagsProvider(output, lookup));
        event.createProvider(SyncLanguageProvider::new);
    }
}
