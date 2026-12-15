package com.breakinblocks.neosync.data;

import com.breakinblocks.neosync.NeoSync;
import com.breakinblocks.neosync.common.block.SyncBlocks;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

public final class SyncBlockTagsProvider extends BlockTagsProvider {
    public SyncBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, NeoSync.MOD_ID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.SHELL_STORAGE.getId()))
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.SHELL_CONSTRUCTOR.getId()))
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.ZERO_POINT_SHELL_STORAGE.getId()))
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.ZERO_POINT_SHELL_CONSTRUCTOR.getId()))
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.MANUAL_SHELL_STORAGE.getId()))
                .add(ResourceKey.create(Registries.BLOCK, SyncBlocks.TREADMILL.getId()));
    }
}
