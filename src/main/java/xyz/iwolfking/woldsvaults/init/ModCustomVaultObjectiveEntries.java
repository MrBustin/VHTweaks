package xyz.iwolfking.woldsvaults.init;

import net.minecraftforge.event.RegistryEvent;
import xyz.iwolfking.vhapi.api.registry.objective.CustomObjectiveRegistryEntry;
import xyz.iwolfking.woldsvaults.objectives.AlchemyCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.AlchemyObjective;
import xyz.iwolfking.woldsvaults.objectives.BallisticBingoCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.BallisticBingoObjective;
import xyz.iwolfking.woldsvaults.objectives.EnchantedElixirCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.EnchantedElixirObjective;
import xyz.iwolfking.woldsvaults.objectives.HauntedBraziersCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.HauntedBraziersObjective;
import xyz.iwolfking.woldsvaults.objectives.UnhingedScavengerCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.UnhingedScavengerObjective;
import xyz.iwolfking.woldsvaults.objectives.ZealotCrystalObjective;
import xyz.iwolfking.woldsvaults.objectives.ZealotObjective;


import java.util.List;

public class ModCustomVaultObjectiveEntries {

    //public static final CustomObjectiveRegistryEntry BRUTAL_BOSSES = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("brutal_bosses", "Brutal Bosses", BrutalBossesCrystalObjective.class, BrutalBossesCrystalObjective::new, BrutalBossesObjective.E_KEY, BrutalBossesObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("brutal_bosses").asItem()).build();
    public static final CustomObjectiveRegistryEntry ENCHANTED_ELIXIR = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("enchanted_elixir", "Enchanted Elixir", EnchantedElixirCrystalObjective.class, EnchantedElixirCrystalObjective::new, EnchantedElixirObjective.E_KEY, EnchantedElixirObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("enchanted_elixir").asItem()).build();
    public static final CustomObjectiveRegistryEntry UNHINGED_SCAVENGER_HUNT = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("unhinged_scavenger", "Unhinged Scavenger Hunt", UnhingedScavengerCrystalObjective.class, UnhingedScavengerCrystalObjective::new, UnhingedScavengerObjective.E_KEY, UnhingedScavengerObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("unhinged_scavenger").asItem()).build();
    public static final CustomObjectiveRegistryEntry HAUNTED_BRAZIERS = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("haunted_braziers", "Haunted Braziers", HauntedBraziersCrystalObjective.class, HauntedBraziersCrystalObjective::new, HauntedBraziersObjective.E_KEY, HauntedBraziersObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("haunted_braziers").asItem()).build();
    public static final CustomObjectiveRegistryEntry BALLISTIC_BINGO = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("ballistic_bingo", "Ballistic Bingo", BallisticBingoCrystalObjective.class, BallisticBingoCrystalObjective::new, BallisticBingoObjective.KEY, BallisticBingoObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("ballistic_bingo").asItem()).build();
    public static final CustomObjectiveRegistryEntry ZEALOT = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("zealot", "Zealot", ZealotCrystalObjective.class, ZealotCrystalObjective::new, ZealotObjective.KEY, ZealotObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("zealot").asItem()).build();
    public static final CustomObjectiveRegistryEntry ALCHEMY = new CustomObjectiveRegistryEntry.CustomObjectiveBuilder("alchemy", "Alchemy", AlchemyCrystalObjective.class, AlchemyCrystalObjective::new, AlchemyObjective.KEY, AlchemyObjective.class).setCrateItem(() -> ModBlocks.getCrateFor("alchemy").asItem()).build();


    public static List<CustomObjectiveRegistryEntry> getEntries() {
        return List.of(ENCHANTED_ELIXIR, UNHINGED_SCAVENGER_HUNT, HAUNTED_BRAZIERS,
                BALLISTIC_BINGO, ZEALOT, ALCHEMY);
    }

    public static void registerCustomObjectives(RegistryEvent.Register<CustomObjectiveRegistryEntry> event) {
        getEntries().forEach(event.getRegistry()::register);
    }
}
