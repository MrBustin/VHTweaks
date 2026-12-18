package xyz.iwolfking.woldsvaults.mixin.the_vault.custom.vault_forge;

import iskallia.vault.client.gui.screen.block.forge.VaultForgeScreen;
import iskallia.vault.config.recipe.ForgeRecipeType;
import iskallia.vault.gear.crafting.recipe.VaultForgeRecipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(value = VaultForgeScreen.class, remap = false)
public class MixinVaultForgeScreen {

    @ModifyConstant(method = "refusal", constant = @Constant(stringValue = "Needs Grandmaster here"))
    private String changeRequirementMessage(String original, VaultForgeRecipe recipe, boolean shift) {
        return recipe.getType() == ForgeRecipeType.FORGED_FOCI
                ? "Requires Grandmaster at Level 80"
                : original;
    }
}
