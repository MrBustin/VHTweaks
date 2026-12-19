package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import iskallia.vault.block.entity.MonolithTileEntity;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.api.util.HauntedBrazierState;

@Mixin(value = MonolithTileEntity.class, remap = false)
public abstract class MixinHauntedBrazierState {
    // Keep the native focus/animation state active for legacy haunted modifier cards.
    @Inject(method = "offersHoverCard", at = @At("RETURN"), cancellable = true)
    private void offerLegacyHauntedCard(CallbackInfoReturnable<Boolean> cir) {
        MonolithTileEntity tile = (MonolithTileEntity) (Object) this;
        if (!cir.getReturnValue() && tile.getBlessing().isEmpty()
                && tile.getTileData().contains(HauntedBrazierState.KEY)) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "load", at = @At("TAIL"), remap = true)
    private void readLegacyState(CompoundTag nbt, CallbackInfo ci) {
        CompoundTag data = ((MonolithTileEntity) (Object) this).getTileData();
        if (nbt.contains("Generated") && !data.contains(HauntedBrazierState.KEY)) {
            CompoundTag state = new CompoundTag();
            state.putBoolean("Generated", nbt.getBoolean("Generated"));
            state.putBoolean("OverStacking", nbt.getBoolean("OverStacking"));
            state.put("Modifiers", nbt.getCompound("Modifiers").copy());
            data.put(HauntedBrazierState.KEY, state);
        }
    }
}
