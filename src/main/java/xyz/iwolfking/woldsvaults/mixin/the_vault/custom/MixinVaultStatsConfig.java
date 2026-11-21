package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import iskallia.vault.config.VaultStatsConfig;
import iskallia.vault.core.vault.stat.VaultChestType;
import iskallia.vault.util.VaultRarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.LinkedHashMap;
import java.util.Map;

@Mixin(value = VaultStatsConfig.class, remap = false)
public abstract class MixinVaultStatsConfig {
    @Shadow private Map<VaultChestType, Map<VaultRarity, Float>> barrels;

    // VH4 reset populates this map without creating it. Config loading still supplies saved values.
    @Inject(method = "reset", at = @At("HEAD"))
    private void initializeBarrelDefaults(CallbackInfo ci) {
        barrels = new LinkedHashMap<>();
    }
}
