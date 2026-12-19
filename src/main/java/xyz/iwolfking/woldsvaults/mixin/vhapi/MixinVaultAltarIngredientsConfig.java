package xyz.iwolfking.woldsvaults.mixin.vhapi;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.altar.AltarInfusionRecipe;
import iskallia.vault.altar.RequiredItems;
import iskallia.vault.config.altar.VaultAltarIngredientsConfig;
import iskallia.vault.config.altar.entry.AltarIngredientEntry;
import iskallia.vault.research.ResearchTree;
import iskallia.vault.util.data.WeightedList;
import iskallia.vault.world.data.PlayerResearchesData;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.vhapi.api.util.ConditionalModUtils;
import xyz.iwolfking.vhapi.init.ModConfigs;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/** Preserve VHAPI's research gates without mutating shared normal/exotic ingredient pools. */
@Mixin(value = VaultAltarIngredientsConfig.class, remap = false)
public abstract class MixinVaultAltarIngredientsConfig {
    @Unique private static final ThreadLocal<ServerPlayer> woldsvaults$recipePlayer = new ThreadLocal<>();

    @Unique
    private static <T> T woldsvaults$withPlayer(ServerPlayer player, Supplier<T> action) {
        ServerPlayer previous = woldsvaults$recipePlayer.get();
        woldsvaults$recipePlayer.set(player);
        try {
            return action.get();
        } finally {
            if (previous == null) woldsvaults$recipePlayer.remove();
            else woldsvaults$recipePlayer.set(previous);
        }
    }

    @WrapMethod(method = "getIngredients(Lnet/minecraft/server/level/ServerPlayer;Lnet/minecraft/core/BlockPos;Liskallia/vault/altar/AltarInfusionRecipe;)Ljava/util/List;")
    private List<RequiredItems> normalRecipe(ServerPlayer player, BlockPos pos, AltarInfusionRecipe previous,
                                           Operation<List<RequiredItems>> original) {
        return woldsvaults$withPlayer(player, () -> original.call(player, pos, previous));
    }

    @WrapMethod(method = "getPlainIngredients")
    private List<RequiredItems> plainRecipe(ServerPlayer player, AltarInfusionRecipe previous,
                                          Operation<List<RequiredItems>> original) {
        return woldsvaults$withPlayer(player, () -> original.call(player, previous));
    }

    @WrapMethod(method = "rerollLine")
    private Optional<RequiredItems> reroll(ServerPlayer player, RequiredItems line, AltarInfusionRecipe previous,
                                          Operation<Optional<RequiredItems>> original) {
        return woldsvaults$withPlayer(player, () -> original.call(player, line, previous));
    }

    @Inject(method = "getPoolsForLevel", at = @At("RETURN"), cancellable = true)
    private void filterPools(CallbackInfoReturnable<Map<String, WeightedList<AltarIngredientEntry>>> cir) {
        ServerPlayer player = woldsvaults$recipePlayer.get();
        if (player == null || ModConfigs.VAULTAR_RESEARCH_GATES == null) return;
        ResearchTree researches = PlayerResearchesData.get(player.getLevel()).getResearches(player);
        Map<String, WeightedList<AltarIngredientEntry>> filtered = new LinkedHashMap<>();
        cir.getReturnValue().forEach((poolId, pool) -> {
            WeightedList<AltarIngredientEntry> allowed = new WeightedList<>();
            pool.forEach((entry, weight) -> {
                List<ItemStack> items = entry.getItems().stream().filter(stack -> {
                    if (stack.isEmpty() || stack.getItem().getRegistryName() == null) return false;
                    String namespace = stack.getItem().getRegistryName().getNamespace();
                    String research = ModConfigs.VAULTAR_RESEARCH_GATES.entries.get(namespace);
                    return ConditionalModUtils.isModPresent(namespace) && (research == null || researches.isResearched(research));
                }).map(ItemStack::copy).toList();
                if (!items.isEmpty()) {
                    AltarIngredientEntry copy = new AltarIngredientEntry(items, 0, 0, entry.getScale());
                    copy.amount = entry.amount;
                    allowed.add(copy, weight.intValue());
                }
            });
            filtered.put(poolId, allowed);
        });
        cir.setReturnValue(filtered);
    }
}
