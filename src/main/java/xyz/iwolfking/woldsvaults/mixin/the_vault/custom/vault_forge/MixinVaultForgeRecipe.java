package xyz.iwolfking.woldsvaults.mixin.the_vault.custom.vault_forge;


import iskallia.vault.config.gear.VaultGearCraftingConfig;
import iskallia.vault.config.recipe.ForgeRecipeType;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import iskallia.vault.util.SidedHelper;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = VaultForgeRecipe.class, remap = false)
public class MixinVaultForgeRecipe {

    @Inject(method = "Liskallia/vault/gear/crafting/recipe/VaultForgeRecipe;canCraft(Lnet/minecraft/world/entity/player/Player;I)Z",
            at = @At("HEAD"),
            cancellable = true)
    private void canCraft(Player player, int level, CallbackInfoReturnable<Boolean> cir){
        VaultForgeRecipe recipe = (VaultForgeRecipe) (Object) this;
        if (recipe.getType() == ForgeRecipeType.FORGED_FOCI && !isEligibleForFociCraft(player, level)) {
            cir.setReturnValue(false);
        }else{
            cir.setReturnValue(true);
        }
    }


    private static boolean isEligibleForFociCraft(Player player, int craftedLevel) {
        if (player == null || craftedLevel < 80) {
            return false;
        }

        int playerLevel = SidedHelper.getVaultLevel(player);
        if (playerLevel < 80) {
            return false;
        }

        int absoluteProficiency = SidedHelper.getPlayerProficiency(player);
        int maxLevelProficiencyCap = VaultGearCraftingConfig.getProficiencyCap(80);
        return absoluteProficiency >= maxLevelProficiencyCap;
    }
}
