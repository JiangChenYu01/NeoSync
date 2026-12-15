package com.breakinblocks.neosync.data;

import com.breakinblocks.neosync.common.entity.damage.FingerstickDamageSource;
import net.minecraft.core.registries.SingleRegistryBootstrap;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.damagesource.DamageScaling;
import net.minecraft.world.damagesource.DamageType;

/** Registers NeoSync's custom damage type in the 26.3 datapack registry. */
public final class SyncDatapackProvider {
    private SyncDatapackProvider() {}

    public static void damageTypes(BootstrapContext<DamageType> ctx) {
        ctx.register(
                FingerstickDamageSource.FINGERSTICK,
                new DamageType("neosync.fingerstick", DamageScaling.NEVER, 0.1F));
    }

    public static final SingleRegistryBootstrap<DamageType> DAMAGE_BOOTSTRAP =
            SyncDatapackProvider::damageTypes;
}
