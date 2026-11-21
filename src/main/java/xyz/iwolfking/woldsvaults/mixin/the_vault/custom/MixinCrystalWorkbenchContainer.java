package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.block.entity.CrystalWorkbenchWorkspace;
import iskallia.vault.container.CrystalWorkbenchContainer;
import iskallia.vault.container.crystal.CrystalWorkbenchPreview;
import iskallia.vault.item.InfusedCatalystItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.extension.CrystalWorkbenchExtension;
import xyz.iwolfking.woldsvaults.api.util.CrystalSizePowerHelper;

@Mixin(value = CrystalWorkbenchContainer.class, remap = false)
public abstract class MixinCrystalWorkbenchContainer implements CrystalWorkbenchExtension {
    @Shadow @Final private CrystalWorkbenchWorkspace workspace;
    @Shadow private CrystalWorkbenchPreview.Outcome outcome;

    @Override
    public void woldsvaults$refundCatalystCapacity(Player player, ItemStack output) {
        if (!(player instanceof ServerPlayer) || output.isEmpty()) return;
        var rows = workspace.listRows();
        int refund = 0;
        for (int row = 0; row < rows.size(); row++) {
            ItemStack ingredient = rows.get(row);
            if (!(ingredient.getItem() instanceof InfusedCatalystItem)) continue;
            int size = InfusedCatalystItem.getSize(ingredient).orElse(0);
            int applied = outcome.report().row(row, ingredient.getCount(), 0).applied();
            for (int count = 0; count < applied; count++) {
                if (size > 0 && CrystalSizePowerHelper.shouldNotConsumeCapacity(player)) refund += size;
            }
        }
        CrystalSizePowerHelper.refundCapacityCost(output, refund);
    }

    @ModifyExpressionValue(method = "quickMoveModifyResult", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;copy()Lnet/minecraft/world/item/ItemStack;", remap = true))
    private ItemStack refundOnQuickMove(ItemStack output, @Local(argsOnly = true) Player player) {
        woldsvaults$refundCatalystCapacity(player, output);
        return output;
    }
}
