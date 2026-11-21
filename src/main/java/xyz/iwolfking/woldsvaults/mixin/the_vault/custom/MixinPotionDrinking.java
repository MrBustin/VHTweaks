package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalRef;
import iskallia.vault.item.bottle.DrinkSource;
import iskallia.vault.item.bottle.PotionDrinking;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.events.vault.UsedVaultBottleEvent;
import xyz.iwolfking.woldsvaults.events.vault.WoldCommonEvents;

@Mixin(value = PotionDrinking.class, remap = false)
public abstract class MixinPotionDrinking {
    @Inject(method = "tryDrink", at = @At(value = "INVOKE", target = "Liskallia/vault/item/bottle/PotionDrinking;applyDrink(Lnet/minecraft/server/level/ServerPlayer;Liskallia/vault/core/vault/Vault;Lnet/minecraft/world/item/ItemStack;)V"), cancellable = true)
    private static void beforeDrink(ServerPlayer player, DrinkSource source, CallbackInfoReturnable<Boolean> cir,
                                    @Local ItemStack potion, @Share("drinkEvent") LocalRef<UsedVaultBottleEvent.Data> event) {
        var data = WoldCommonEvents.VAULT_BOTTLE_DRINK.invoke(player.level, player.blockPosition(), player, potion);
        event.set(data);
        if (data.isCancelled()) cir.setReturnValue(false);
    }

    @WrapOperation(method = "tryDrink", at = @At(value = "INVOKE", target = "Liskallia/vault/item/bottle/PotionDrinking;consumeCharge(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/world/item/ItemStack;I)V"))
    private static void consumeCharge(ServerPlayer player, ItemStack potion, int charges, Operation<Void> original,
                                      @Share("drinkEvent") LocalRef<UsedVaultBottleEvent.Data> event) {
        if (event.get() == null || event.get().shouldConsumeCharge()) original.call(player, potion, charges);
    }
}
