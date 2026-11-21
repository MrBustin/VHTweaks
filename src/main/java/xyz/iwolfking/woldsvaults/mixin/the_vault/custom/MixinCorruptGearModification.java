package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.gear.modification.operation.CorruptGearModification;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import xyz.iwolfking.woldsvaults.api.util.PrestigePowerHelper;
import xyz.iwolfking.woldsvaults.prestige.GearSealerPrestigePower;

@Mixin(value = CorruptGearModification.class, remap = false)
public abstract class MixinCorruptGearModification {
    @ModifyExpressionValue(method = "doModification", at = @At(value = "INVOKE", target = "Liskallia/vault/gear/modification/GearSealDeals;addShare(Lnet/minecraft/world/item/ItemStack;)F"))
    private float favorAddingVorpal(float original, @Local(argsOnly = true) Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) return original;
        float chance = 0;
        for (GearSealerPrestigePower power : PrestigePowerHelper.getPrestigePowersOfType(serverPlayer, GearSealerPrestigePower.class)) {
            chance = Math.max(chance, power.getSealChance());
        }
        // Convert the same share of replacement outcomes into additions using the native roll.
        return original + (1 - original) * Math.max(0, Math.min(1, chance));
    }
}
