package com.breakinblocks.neosync.common.item;

import com.breakinblocks.neosync.NeoSync;
import com.breakinblocks.neosync.compat.guideme.GuideMeCompat;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SyncCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoSync.MOD_ID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SYNC_TAB = CREATIVE_MODE_TABS.register(
            "sync_tab",
            () -> CreativeModeTab.builder(CreativeModeTab.Row.TOP, 0)
                    .icon(() -> new ItemStack(SyncItems.SYNC_CORE.get()))
                    .title(Component.translatable("creativetab.neosync"))
                    .build());
}
