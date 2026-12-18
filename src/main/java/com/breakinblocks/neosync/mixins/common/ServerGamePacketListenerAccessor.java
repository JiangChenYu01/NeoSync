package com.breakinblocks.neosync.mixins.common;

import net.minecraft.server.network.ServerGamePacketListenerImpl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Compile-time accessors for {@code ServerGamePacketListenerImpl} members that
 * 26.3 keeps private. The matching Access Transformer entry
 * ({@code META-INF/accesstransformer.cfg}) opens them at runtime.
 */
@Mixin(ServerGamePacketListenerImpl.class)
public interface ServerGamePacketListenerAccessor {
    @Accessor("waitingForRespawn")
    boolean neosync$getWaitingForRespawn();

    @Accessor("waitingForRespawn")
    void neosync$setWaitingForRespawn(boolean waitingForRespawn);

    @Invoker("markClientLoaded")
    void neosync$markClientLoaded();
}
