package xyz.iwolfking.woldsvaults.mixin.client;

import iskallia.vault.gear.modification.GearModification;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import xyz.iwolfking.woldsvaults.init.ModGearModifications;
import java.util.List;

@Mixin(targets = "iskallia.vault.client.gui.screen.block.artisan.ArtisanFocusButtons$Group", remap = false)
public abstract class MixinArtisanFocusGroup {
    @ModifyVariable(method = "<init>", at = @At("HEAD"), argsOnly = true)
    private static List<List<GearModification>> addCustomFoci(List<List<GearModification>> rows) {
        if (rows.size() == 1 && rows.get(0).equals(List.of(iskallia.vault.init.ModGearModifications.MIDAS_TOUCH))) {
            return List.of(
                    List.of(iskallia.vault.init.ModGearModifications.MIDAS_TOUCH, ModGearModifications.BLAZING_GEAR_MODIFICATION),
                    List.of(ModGearModifications.UNUSUAL_GEAR_MODIFICATION, ModGearModifications.EMPOWERED_FUNDAMENTAL_GEAR_MODIFICATION));
        }
        return rows;
    }
}
