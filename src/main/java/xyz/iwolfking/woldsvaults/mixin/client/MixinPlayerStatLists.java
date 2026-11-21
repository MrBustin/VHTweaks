package xyz.iwolfking.woldsvaults.mixin.client;

import iskallia.vault.client.gui.screen.player.stats.PlayerStatLists;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = PlayerStatLists.class, remap = false)
public abstract class MixinPlayerStatLists {
    @Inject(method = "sourceName", at = @At("HEAD"), cancellable = true)
    private static void nameCustomStatSources(String source, CallbackInfoReturnable<String> cir) {
        switch (source) {
            case "woldsvaults:armor_sets" -> cir.setReturnValue("Armor Sets");
            case "woldsvaults:powers" -> cir.setReturnValue("Powers");
            case "woldsvaults:thorns_scaling" -> cir.setReturnValue("Thorns Scaling");
        }
    }
}
