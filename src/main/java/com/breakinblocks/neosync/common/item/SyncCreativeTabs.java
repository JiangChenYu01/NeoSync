package com.breakinblocks.neosync.common.item;

import com.breakinblocks.neosync.NeoSync;
import com.breakinblocks.neosync.compat.guideme.GuideMeCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = NeoSync.MOD_ID)
public class SyncCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoSync.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SYNC_TAB = CREATIVE_MODE_TABS.register(
            "sync_tab",
            () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .icon(() -> new ItemStack(SyncItems.SYNC_CORE.get()))
                    .title(Component.translatable("creativetab.neosync"))
                    .build());

    // 26.3: CreativeModeTab.Output is protected; tab contents are filled
    // through the BuildCreativeModeTabContentsEvent instead.
    @SubscribeEvent
    public static void buildTabContents(BuildCreativeModeTabContentsEvent event) {
        if (!SYNC_TAB.key().equals(event.getTabKey())) {
            return;
        }
        event.accept(new ItemStack(SyncItems.SYNC_CORE.get()));
        event.accept(new ItemStack(SyncItems.SHELL_STORAGE.get()));
        event.accept(new ItemStack(SyncItems.SHELL_CONSTRUCTOR.get()));
        event.accept(new ItemStack(SyncItems.ZERO_POINT_SHELL_STORAGE.get()));
        event.accept(new ItemStack(SyncItems.ZERO_POINT_SHELL_CONSTRUCTOR.get()));
        event.accept(new ItemStack(SyncItems.MANUAL_SHELL_STORAGE.get()));
        event.accept(new ItemStack(SyncItems.TREADMILL.get()));
        if (GuideMeCompat.isLoaded()) {
            event.accept(GuideMeCompat.createGuideItem());
        }
    }
}
