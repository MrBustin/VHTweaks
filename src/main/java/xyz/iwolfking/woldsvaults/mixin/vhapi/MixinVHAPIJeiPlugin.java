package xyz.iwolfking.woldsvaults.mixin.vhapi;

import iskallia.vault.item.crystal.objective.CrystalObjective;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xyz.iwolfking.vhapi.integration.jevh.VHAPIJEIPlugin;
import xyz.iwolfking.woldsvaults.jei.WoldsSealHelper;

@Mixin(value = VHAPIJEIPlugin.class, remap = false)
public class MixinVHAPIJeiPlugin {

    @Redirect(method = "lambda$getObjectivesPerLevel$31", at = @At(value = "INVOKE", target = "Lxyz/iwolfking/vhapi/integration/wolds/WoldsSealHelper;getSealFromObjective(Liskallia/vault/item/crystal/objective/CrystalObjective;)Lnet/minecraft/world/item/ItemStack;", remap = false))
    private static ItemStack redirectGetObjectivesPerLevel(CrystalObjective objective) {
        return WoldsSealHelper.getSealFromObjective(objective);
    }

}
