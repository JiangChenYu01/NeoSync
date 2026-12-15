package com.breakinblocks.neosync.data;

import com.breakinblocks.neosync.NeoSync;
import com.breakinblocks.neosync.common.block.SyncBlocks;
import com.breakinblocks.neosync.common.item.SyncItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementHolder;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementType;
import net.minecraft.advancements.triggers.CriteriaTriggers;
import net.minecraft.advancements.triggers.Criterion;
import net.minecraft.advancements.triggers.ImpossibleTrigger;
import net.minecraft.advancements.triggers.InventoryChangeTrigger;
import net.minecraft.advancements.triggers.ItemUsedOnLocationTrigger;
import net.minecraft.data.advancements.AdvancementSubProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class SyncAdvancementProvider extends AdvancementSubProvider {
    public SyncAdvancementProvider(BootstrapContext<Advancement> context) {
        super(context);
    }

    @Override
    public void generate() {
        AdvancementHolder root = Advancement.Builder.advancement()
                .rootDisplay(
                        new net.minecraft.world.item.ItemStackTemplate(SyncItems.SYNC_CORE.get()),
                        Component.translatable("advancements.neosync.root.title"),
                        Component.translatable("advancements.neosync.root.description"),
                        Identifier.withDefaultNamespace("textures/block/gray_concrete.png"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false)
                .addCriterion("has_sync_core",
                        InventoryChangeTrigger.TriggerInstance.hasItems(SyncItems.SYNC_CORE.get()))
                .save(output, NeoSync.locate("main/root").toString());

        Advancement.Builder.advancement()
                .parent(root)
                .display(
                        new net.minecraft.world.item.ItemStackTemplate(SyncBlocks.SHELL_CONSTRUCTOR.get().asItem()),
                        Component.translatable("advancements.neosync.place_constructor.title"),
                        Component.translatable("advancements.neosync.place_constructor.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false)
                .addCriterion("placed_constructor", placed(SyncBlocks.SHELL_CONSTRUCTOR.get()))
                .addCriterion("placed_zero_point_constructor", placed(SyncBlocks.ZERO_POINT_SHELL_CONSTRUCTOR.get()))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(output, NeoSync.locate("main/place_constructor").toString());

        Advancement.Builder.advancement()
                .parent(root)
                .display(
                        new net.minecraft.world.item.ItemStackTemplate(SyncBlocks.SHELL_STORAGE.get().asItem()),
                        Component.translatable("advancements.neosync.place_storage.title"),
                        Component.translatable("advancements.neosync.place_storage.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false)
                .addCriterion("placed_storage", placed(SyncBlocks.SHELL_STORAGE.get()))
                .addCriterion("placed_zero_point_storage", placed(SyncBlocks.ZERO_POINT_SHELL_STORAGE.get()))
                .addCriterion("placed_manual_storage", placed(SyncBlocks.MANUAL_SHELL_STORAGE.get()))
                .requirements(AdvancementRequirements.Strategy.OR)
                .save(output, NeoSync.locate("main/place_storage").toString());

        Advancement.Builder.advancement()
                .parent(root)
                .display(
                        new net.minecraft.world.item.ItemStackTemplate(SyncBlocks.TREADMILL.get().asItem()),
                        Component.translatable("advancements.neosync.place_treadmill.title"),
                        Component.translatable("advancements.neosync.place_treadmill.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false)
                .addCriterion("placed_treadmill", placed(SyncBlocks.TREADMILL.get()))
                .save(output, NeoSync.locate("main/place_treadmill").toString());

        AdvancementHolder firstSync = Advancement.Builder.advancement()
                .parent(root)
                .display(
                        new net.minecraft.world.item.ItemStackTemplate(SyncBlocks.SHELL_STORAGE.get().asItem()),
                        Component.translatable("advancements.neosync.first_sync.title"),
                        Component.translatable("advancements.neosync.first_sync.description"),
                        AdvancementType.TASK,
                        true,
                        true,
                        false)
                .addCriterion("synced", impossible())
                .save(output, NeoSync.locate("main/first_sync").toString());

        Advancement.Builder.advancement()
                .parent(firstSync)
                .display(
                        new net.minecraft.world.item.ItemStackTemplate(SyncItems.SYNC_CORE.get()),
                        Component.translatable("advancements.neosync.cross_dim_sync.title"),
                        Component.translatable("advancements.neosync.cross_dim_sync.description"),
                        AdvancementType.GOAL,
                        true,
                        true,
                        false)
                .addCriterion("synced_cross_dim", impossible())
                .save(output, NeoSync.locate("main/cross_dim_sync").toString());
    }

    private Criterion<ItemUsedOnLocationTrigger.TriggerInstance> placed(
            net.minecraft.world.level.ItemLike block) {
        return ItemUsedOnLocationTrigger.TriggerInstance.placedBlock(
                output.lookup(net.minecraft.core.registries.Registries.BLOCK), (net.minecraft.world.level.block.Block) block);
    }

    private static Criterion<ImpossibleTrigger.TriggerInstance> impossible() {
        return new Criterion<>(CriteriaTriggers.IMPOSSIBLE, new ImpossibleTrigger.TriggerInstance());
    }
}
