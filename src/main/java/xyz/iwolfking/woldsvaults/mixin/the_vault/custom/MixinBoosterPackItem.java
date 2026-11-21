package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.config.card.BoosterPackConfig;
import iskallia.vault.core.card.Card;
import iskallia.vault.core.random.RandomSource;
import iskallia.vault.item.BoosterPackItem;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xyz.iwolfking.woldsvaults.api.util.IPlayerOutcomeHandler;


import java.util.List;

@Mixin(value = BoosterPackItem.class, remap = false)
public class MixinBoosterPackItem {
    @Redirect(method = "rollOutcomes", at = @At(value = "INVOKE", target = "Liskallia/vault/config/card/BoosterPackConfig;getOutcomes(Ljava/lang/String;Liskallia/vault/core/random/RandomSource;)Ljava/util/List;", remap = false), remap = false)
    private static List<Card> passPlayerToOutcomes(BoosterPackConfig instance, String id, RandomSource random, @Local(argsOnly = true) Entity holder) {
        return holder instanceof Player player
                ? ((IPlayerOutcomeHandler) instance).woldsVaults$getOutcomes(player, id, random)
                : instance.getOutcomes(id, random);
    }
}
