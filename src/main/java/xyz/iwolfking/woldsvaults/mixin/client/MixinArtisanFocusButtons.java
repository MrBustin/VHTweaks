package xyz.iwolfking.woldsvaults.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.artisan.ArtisanFocusButtons", remap = false)
public abstract class MixinArtisanFocusButtons {
    @ModifyConstant(method = "rowY", constant = @Constant(intValue = 30))
    private static int fitFiveRows(int original) {
        return 24;
    }
}
