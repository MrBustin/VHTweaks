package xyz.iwolfking.woldsvaults.jei;

import iskallia.vault.item.crystal.objective.BingoCrystalObjective;
import iskallia.vault.item.crystal.objective.CakeCrystalObjective;
import iskallia.vault.item.crystal.objective.CrystalObjective;
import iskallia.vault.item.crystal.objective.ElixirCrystalObjective;
import iskallia.vault.item.crystal.objective.HeraldCrystalObjective;
import iskallia.vault.item.crystal.objective.MonolithCrystalObjective;
import iskallia.vault.item.crystal.objective.PvPCrystalObjective;
import iskallia.vault.item.crystal.objective.RaidCrystalObjective;
import iskallia.vault.item.crystal.objective.RoyaleCrystalObjective;
import iskallia.vault.item.crystal.objective.ScavengerCrystalObjective;
import iskallia.vault.item.crystal.objective.VaultRuneBossCrystalObjective;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag.Default;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.objectives.AlchemyCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.EnchantedElixirCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.HauntedBraziersCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.ScalingBallisticBingoCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.UnhingedScavengerCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.ZealotCrystalObjective;

public class WoldsSealHelper {
    public WoldsSealHelper() {
    }

    public static ItemStack getSealFromObjective(CrystalObjective objective) {
        List<Component> tooltips = new ArrayList();
        objective.addText(tooltips, 0, Default.NORMAL, 0.0F, 0);
        if (objective instanceof AlchemyCrystalObjective) {
            return ModItems.CRYSTAL_SEAL_ALCHEMY.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof HauntedBraziersCrystalObjective) {
            return ModItems.CRYSTAL_SEAL_SPIRITS.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof EnchantedElixirCrystalObjective) {
            return ModItems.CRYSTAL_SEAL_ENCHANTER.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof ScalingBallisticBingoCrystalObjective) {
            return ModItems.CRYSTAL_SEAL_DOOMSAYER.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof ZealotCrystalObjective) {
            return ModItems.TOME_OF_TENOS.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof UnhingedScavengerCrystalObjective) {
            return ModItems.CRYSTAL_SEAL_UNHINGED.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof ElixirCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_SAGE.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof MonolithCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_SCOUT.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof RoyaleCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_VAULT_ROYALE.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof PvPCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_PVP.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof VaultRuneBossCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_EXECUTIONER.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof BingoCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_PROPHET.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof CakeCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_CAKE.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof HeraldCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_HERALD.getDefaultInstance().setHoverName(tooltips.get(0));
        } else if (objective instanceof RaidCrystalObjective) {
            return iskallia.vault.init.ModItems.CRYSTAL_SEAL_RAID.getDefaultInstance().setHoverName(tooltips.get(0));
        } else {
            return objective instanceof ScavengerCrystalObjective ? iskallia.vault.init.ModItems.CRYSTAL_SEAL_HUNTER.getDefaultInstance().setHoverName(tooltips.get(0)) : (new ItemStack(iskallia.vault.init.ModItems.CRYSTAL_SEAL_EMPTY)).setHoverName(tooltips.get(0));
        }
    }
}
