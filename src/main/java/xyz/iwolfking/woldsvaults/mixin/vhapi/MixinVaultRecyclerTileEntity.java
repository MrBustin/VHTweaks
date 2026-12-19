package xyz.iwolfking.woldsvaults.mixin.vhapi;

import iskallia.vault.block.entity.VaultRecyclerTileEntity;
import iskallia.vault.config.VaultRecyclerConfig.RecyclerOutput;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.vhapi.api.data.api.CustomRecyclerOutputs;

import java.util.UUID;

/** VH 4.3 bridge for VHAPI's configured recycler outputs. */
@Mixin(value = VaultRecyclerTileEntity.class, remap = false)
public abstract class MixinVaultRecyclerTileEntity {
    @Shadow @Final private VaultRecyclerTileEntity.RecyclerInventory inventory;
    @Shadow private UUID gearIdProcessing;
    @Shadow protected abstract boolean canCraft();
    @Shadow private void startProcess(UUID id) { throw new AssertionError(); }
    @Shadow private void triggerItemChange() { throw new AssertionError(); }

    @Unique private ItemStack woldsvaults$customInput = ItemStack.EMPTY;

    @Unique
    private static RecyclerOutput woldsvaults$output(ItemStack input) {
        return input.isEmpty() ? null : CustomRecyclerOutputs.CUSTOM_OUTPUTS.get(input.getItem().getRegistryName());
    }

    @Inject(method = "isValidInput", at = @At("HEAD"), cancellable = true)
    private void acceptCustomInput(ItemStack input, CallbackInfoReturnable<Boolean> cir) {
        if (woldsvaults$output(input) != null) cir.setReturnValue(true);
    }

    @Inject(method = "getResultPercentage", at = @At("HEAD"), cancellable = true)
    private void customPercentage(ItemStack input, CallbackInfoReturnable<Float> cir) {
        if (woldsvaults$output(input) != null) cir.setReturnValue(1.0F);
    }

    @Inject(method = "getRecipeOutput", at = @At("HEAD"), cancellable = true)
    private void customRecipe(CallbackInfoReturnable<RecyclerOutput> cir) {
        RecyclerOutput output = woldsvaults$output(inventory.getItem(0));
        if (output != null) cir.setReturnValue(output);
    }

    @Inject(method = "rollOutputs", at = @At("HEAD"), cancellable = true)
    private static void rollCustomOutputs(ItemStack input, CallbackInfoReturnable<VaultRecyclerTileEntity.RecycledOutputs> cir) {
        RecyclerOutput output = woldsvaults$output(input);
        if (output != null) {
            cir.setReturnValue(new VaultRecyclerTileEntity.RecycledOutputs(output.generateMainOutput(0.0F),
                    output.generateExtraOutput1(input, 0.0F), output.generateExtraOutput2(input, 0.0F)));
        }
    }

    @Inject(method = "triggerItemChange", at = @At("HEAD"), cancellable = true)
    private void startCustomInput(CallbackInfo ci) {
        ItemStack input = inventory.getItem(0);
        if (woldsvaults$output(input) == null) {
            woldsvaults$customInput = ItemStack.EMPTY;
            return;
        }
        if (gearIdProcessing == null || !ItemStack.isSameItemSameTags(input, woldsvaults$customInput)) {
            startProcess(canCraft() ? UUID.randomUUID() : null);
            woldsvaults$customInput = input.copy();
        }
        ci.cancel();
    }

    @Inject(method = "continueWithNextPiece", at = @At("TAIL"))
    private void continueCustomStack(CallbackInfo ci) {
        if (woldsvaults$output(inventory.getItem(0)) != null) {
            // Native continuation only knows RecyclableItem UUIDs; configured plain items need one too.
            startProcess(null);
            triggerItemChange();
        }
    }
}
