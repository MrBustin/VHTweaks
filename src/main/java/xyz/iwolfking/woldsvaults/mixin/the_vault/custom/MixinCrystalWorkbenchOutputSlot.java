package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import iskallia.vault.container.CrystalWorkbenchContainer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.extension.CrystalWorkbenchExtension;

@Mixin(targets = "iskallia.vault.container.CrystalWorkbenchContainer$2", remap = false)
public abstract class MixinCrystalWorkbenchOutputSlot {
    @Inject(method = "onTake", at = @At("HEAD"), remap = true)
    private void refundOnTake(Player player, ItemStack output, CallbackInfo ci) {
        if (player.containerMenu instanceof CrystalWorkbenchExtension workbench) {
            workbench.woldsvaults$refundCatalystCapacity(player, output);
        }
    }
}
