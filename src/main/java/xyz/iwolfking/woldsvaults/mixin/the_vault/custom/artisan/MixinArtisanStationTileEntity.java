package xyz.iwolfking.woldsvaults.mixin.the_vault.custom.artisan;

import iskallia.vault.block.entity.VaultArtisanStationTileEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = VaultArtisanStationTileEntity.class, remap = false)
public abstract class MixinArtisanStationTileEntity {
    // Keep the custom legacy slots available to the native stash migration.
    @ModifyConstant(method = "<init>", constant = @Constant(intValue = 17))
    private int retainLegacyInventory(int original) {
        return 21;
    }
}
