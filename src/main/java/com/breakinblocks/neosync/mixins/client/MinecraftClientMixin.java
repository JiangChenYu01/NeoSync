package com.breakinblocks.neosync.mixins.client;

import com.breakinblocks.neosync.client.gui.controller.DeathScreenController;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = Gui.class, priority = 1001)
public abstract class MinecraftClientMixin {
    /**
     * In 26.3 the "open the death screen when the player dies" check moved
     * from {@code Minecraft.setScreen} to {@code Gui.tick} (the first
     * {@code isDeadOrDying()} call, guarded by {@code screen == null}).
     * Redirect it so a suspended death screen stays suspended.
     */
    @Redirect(
            method = "tick",
            at =
                    @At(
                            value = "INVOKE",
                            target = "Lnet/minecraft/client/player/LocalPlayer;isDeadOrDying()Z",
                            ordinal = 0),
            require = 1)
    private boolean sync$isPlayerDead(LocalPlayer player) {
        return player.isDeadOrDying() && !DeathScreenController.isSuspended();
    }
}
