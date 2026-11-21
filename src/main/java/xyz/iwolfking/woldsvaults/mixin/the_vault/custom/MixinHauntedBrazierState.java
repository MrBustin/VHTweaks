package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import iskallia.vault.block.entity.MonolithTileEntity;
import net.minecraft.nbt.CompoundTag;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.util.HauntedBrazierState;

@Mixin(value = MonolithTileEntity.class, remap = false)
public abstract class MixinHauntedBrazierState {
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
