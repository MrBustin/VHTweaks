package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.util.StringUtils;
import net.minecraft.data.DataGenerator;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.LanguageProvider;
import xyz.iwolfking.vhapi.api.registry.objective.CustomObjectiveRegistryEntry;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.init.*;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class ModLanguageProvider extends LanguageProvider {

    private static final Map<String, String> LANG_REGISTRY = new HashMap<>();
    private static final Map<Item, String> ITEM_REGISTRY = new HashMap<>();

    public ModLanguageProvider(DataGenerator gen) {
        super(gen, WoldsVaults.MOD_ID, "en_us");
    }

    public static void register(String id, String text) {
        LANG_REGISTRY.put(id, text);
    }

    public static void register(Item item, String text) {
        ITEM_REGISTRY.put(item, text);
    }

    public void add(CustomObjectiveRegistryEntry entry, String text) {
        add("objective." + entry.getRegistryName().getNamespace() + "." + entry.getRegistryName().getPath(), text);
        add("objective." + VaultMod.MOD_ID + "." + entry.getRegistryName().getPath(), text);
    }

    @Override
    protected void addTranslations() {
        LANG_REGISTRY.forEach(this::add);
        ITEM_REGISTRY.forEach(this::add);

        ModCustomVaultObjectiveEntries.getEntries().forEach(customObjectiveRegistryEntry -> {
            add(customObjectiveRegistryEntry, customObjectiveRegistryEntry.getName());
        });

        add("button.woldsvaults.refresh", "Refresh");

        add(ModEntities.LOGINAR, "Alien");
        add(ModEntities.ASTRAL_STALKER, "Astral Stalker");
        add(ModEntities.NEBULA_SENTINEL, "Nebula Sentinel");
        add(ModEntities.STAR_DEVOURER_ENTITY, "Star Beast");
        add(ModEntities.SINGULARITY_CREEPER, "Singularity Creeper");
        add(ModEntities.CUSTOM_FANGS, "Fangs");
        add(ModEntities.JACK_BOX, "Jack In The Box");
        add(ModEntities.VAULT_NECROMANCER, "Vault Necromancer");
        add(ModEntities.WITCHSKALL, "Witchskall");
        add(ModEntities.WOLD, "Wold");
        add(ModEntities.GREEN_GHOST, "Toxic Ghost");
        add(ModEntities.BLACK_GHOST, "Unholy Ghost");
        add(ModEntities.BLUE_GHOST, "Chilly Ghost");
        add(ModEntities.BROWN_GHOST, "Cursed Ghost");
        add(ModEntities.DARK_BLUE_GHOST, "Arcane Ghost");
        add(ModEntities.DARK_GRAY_GHOST, "Steel Ghost");
        add(ModEntities.DARK_RED_GHOST, "Crimson Ghost");
        add(ModEntities.PURPLE_GHOST, "Enchanted Ghost");
        add(ModEntities.RED_GHOST, "Red Ghost");
        add(ModEntities.YELLOW_GHOST, "Rapid Ghost");
        add(ModEntities.HOSTILE_TURKEY, "Aggressive Turkey");
        add(ModEntities.HOSTILE_CHICKEN, "Aggressive Chicken");
        add(ModEntities.HOSTILE_SHEEP, "Aggressive Sheep");
        add(ModEntities.HOSTILE_PIG, "Aggressive Pig");
        add(ModEntities.CRANBERRY_SLIME, "Cranberry Sauce Slime");

        add(ModEffects.BLOOD_CHAKRA, "Blood Chakra");
        add(ModEffects.BURN, "Burning");
        add(ModEffects.COLOSSUS, "Colossus");
        add(ModEffects.DISARMING_MOMENTUM, "Disarming Momentum");
        add(ModEffects.ECHOING, "Echoing");
        add(ModEffects.EMPOWER_FIRE_AURA, "Empower Fire Aura");
        add(ModEffects.GROWING, "Growing");
        add(ModEffects.HEMORRHAGED, "Hemorrhaged");
        add(ModEffects.LEGACY_MANA_SHIELD, "Legacy Mana Shield");
        add(ModEffects.LEVITATEII, "Levitate II");
        add(ModEffects.MOMENTUM_ENGINE, "Momentum Engine");
        add(ModEffects.REAVING, "Reaved");
        add(ModEffects.SAFER_SPACE, "Safer Space");
        add(ModEffects.SHIELD_WALL, "Shield Wall");
        add(ModEffects.SHRINKING, "Shrinking");
        add(ModEffects.SNEAKY_GETAWAY, "Sneaky Getaway");
        add(ModEffects.STACKING_BURN, "Burning... but worse");

        add("jei.the_vault.completion_crate_unhinged_scavenger_loot", "Unhinged Scavenger Crate");
        add("jei.the_vault.completion_crate_haunted_braziers_loot", "Haunted Braziers Crate");
        add("jei.the_vault.completion_crate_enchanted_elixir_loot", "Enchanted Elixir Crate");
        add("jei.the_vault.completion_crate_zealot_loot", "Zealot Crate");
        add("jei.the_vault.completion_crate_bingo_wold_loot", "Bingo Crate");
        add("jei.the_vault.completion_crate_ballistic_bingo_loot", "Ballistic Bingo Crate");
        add("jei.the_vault.completion_crate_brutal_bosses_loot", "Brutal Bosses Crate");
        add("jei.the_vault.digsite_sand_loot", "Digsite Sand");
        add("jei.the_vault.iskallian_leaves_loot", "Iskallian Leaves");
        add("jei.the_vault.hellish_sand_loot", "Hellish Sand");
        add("jei.the_vault.vendor_pedestal_loot", "Vendor Pedestal");
        add("jei.the_vault.dungeon_pedestal_loot", "Dungeon Pedestal");
        add("jei.the_vault.treasure_pedestal_loot", "Treasure Pedestal");

        add(ModBlocks.BLUE_CARDBOARD_BOX, "Blue Cardboard Box");
        add(ModBlocks.VAULT_SALVAGER_BLOCK, "Vault Salvager");
        add(ModBlocks.DUNGEON_PEDESTAL_BLOCK, "Dungeon Pedestal");
        add(ModBlocks.ISKALLIAN_LEAVES_BLOCK, "Iskallian Leaves");
        add(ModBlocks.HELLISH_SAND_BLOCK, "Hellish Sand");
        add(ModBlocks.BLUE_NETHER_BRICK_STAIRS, "Blue Nether Brick Stairs");
        add(ModBlocks.BREWING_ALTAR, "Brewing Altar");
        add(ModBlocks.CHROMATIC_GOLD_BLOCK, "Block of Chromatic Gold");
        add(ModBlocks.VELVET_BED_WHITE, "White Velvet Bed");
        add(ModBlocks.VELVET_BED_ORANGE, "Orange Velvet Bed");
        add(ModBlocks.VELVET_BED_MAGENTA, "Magenta Velvet Bed");
        add(ModBlocks.VELVET_BED_LIGHT_BLUE, "Light Blue Velvet Bed");
        add(ModBlocks.VELVET_BED_YELLOW, "Yellow Velvet Bed");
        add(ModBlocks.VELVET_BED_LIME, "Lime Velvet Bed");
        add(ModBlocks.VELVET_BED_PINK, "Pink Velvet Bed");
        add(ModBlocks.VELVET_BED_GRAY, "Gray Velvet Bed");
        add(ModBlocks.VELVET_BED_LIGHT_GRAY, "Light Gray Velvet Bed");
        add(ModBlocks.VELVET_BED_CYAN, "Cyan Velvet Bed");
        add(ModBlocks.VELVET_BED_PURPLE, "Purple Velvet Bed");
        add(ModBlocks.VELVET_BED_BLUE, "Blue Velvet Bed");
        add(ModBlocks.VELVET_BED_BROWN, "Brown Velvet Bed");
        add(ModBlocks.VELVET_BED_GREEN, "Green Velvet Bed");
        add(ModBlocks.VELVET_BED_RED, "Red Velvet Bed");
        add(ModBlocks.VELVET_BED_BLACK, "Black Velvet Bed");
        add(ModBlocks.COMPRESSED_VAULT_CARBON, "Vault Carbon Block");
        add(ModBlocks.COMPRESSED_VAULT_DIAMOND_BLOCK, "1x Compressed Vault Diamond Block");
        add(ModBlocks.COMPRESSED_VAULT_ESSENCE, "Vault Essence Block");
        add(ModBlocks.COMPRESSED_VAULT_ESSENCE_2, "1x Compressed Vault Essence Block");
        add(ModBlocks.CRACKED_ORNATE_BRICKS, "Cracked Ornate Bricks");
        add(ModBlocks.CRYSTAL_TRADER_CONTROLLER, "Mr. White Controller");
        add(ModBlocks.CRYSTALLIZED_STONE, "Crystallized Stone");
        add(ModBlocks.CUT_CALCITE_BRICKS, "Cut Calcite Bricks");
        add(ModBlocks.ENCHANTED_FIRE, "Enchanted Fire");
        add(ModBlocks.EVENT_ACTIVE_BLOCK, "Event Active Block");
        add(ModBlocks.EVENT_BLOCK, "Event Block");
        add(ModBlocks.EVENT_CONDITION_BLOCK, "Event Condition Block");
        add(ModBlocks.FOOLS_GOLD, "Fools Gold");
        add(ModBlocks.GILDED_BRICKS, "Gilded Bricks");
        add(ModBlocks.GILDED_PILLAR, "Gilded Pillar");
        add(ModBlocks.GLOBE_EXPANDER, "Globe Expander");
        add(ModBlocks.GREEN_CARDBOARD_BOX, "Green Cardboard Box");
        add(ModBlocks.IDONA_BRICKS, "Idona Bricks");
        add(ModBlocks.IDONA_DARK_SMOOTH_BRICKS, "Idona Dark Smooth Bricks");
        add(ModBlocks.IDONA_GEMMED_BLOCK, "Idona Gemmed Block");
        add(ModBlocks.IDONA_SAND, "Idona Sand");
        add(ModBlocks.KNOWLEDGE_STAR_BLOCK, "Block of Knowledge");
        add(ModBlocks.LOOT_STATUE_VAULT, "Vault Loot Statue");
        add(ModBlocks.LOOT_STATUE_GIFT, "Gift Loot Statue");
        add(ModBlocks.LOOT_STATUE_GIFT_MEGA, "Mega Gift Loot Statue");
        add(ModBlocks.LOOT_STATUE_ARENA, "Arena Loot Statue");
        add(ModBlocks.ORNATE_BRICKS, "Ornate Bricks");
        add(ModBlocks.POLISHED_CALCITE_PILLAR, "Polished Calcite Pillar");
        add(ModBlocks.POLISHED_CUT_CALCITE_STAIRS, "Polished Cut Calcite Stairs");
        add(ModBlocks.POWER_BLOCK, "Power Block");
        add(ModBlocks.RAID_PLAQUE, "Raid Plaque");
        add(ModBlocks.RED_CARDBOARD_BOX, "Red Cardboard Box");
        add(ModBlocks.RED_NETHER_BRICK_STAIRS, "Red Nether Brick Stairs");
        add(ModBlocks.DECO_BOSS_RUNE_PILLAR_BLOCK, "Deco Rune Pillar");
        add(ModBlocks.SMOOTH_CRACKED_GILDED_BRICKS, "Smooth Cracked Gilded Bricks");
        add(ModBlocks.SMOOTH_GILDED_BRICKS, "Smooth Gilded Bricks");
        add(ModBlocks.SMOOTH_SANDSTONE_STAIRS, "Smooth Sandstone Stairs");
        add(ModBlocks.STATUE_CAULDRON, "Statue Cauldron");
        add(ModBlocks.TEMPLE_CONTROLLER, "Temple Controller");
        add(ModBlocks.TEMPLE_CONTROLLER_PROXY, "Temple Proxy");
        add(ModBlocks.TENOS_BOOKSHELF, "Tenos Bookshelf");
        add(ModBlocks.TENOS_BRICKS, "Tenos Bricks");
        add(ModBlocks.TENOS_DARK_SMOOTH_BRICKS, "Tenos Dark Smooth Bricks");
        add(ModBlocks.TENOS_GEMMED_BLOCK, "Tenos Gemmed Block");
        add(ModBlocks.TENOS_LOG, "Tenos Log");
        add(ModBlocks.TENOS_SAND, "Tenos Sand");
        add(ModBlocks.VAULT_STONE_BRICK_STAIRS, "Vault Stone Brick Stairs");
        add(ModBlocks.VAULT_STONE_PILLAR, "Vault Stone Pillar");
        add(ModBlocks.VELARA_BLOOMING_LOG, "Velara Blooming Log");
        add(ModBlocks.VELARA_BRICKS, "Velara Bricks");
        add(ModBlocks.VELARA_DARK_SMOOTH_BRICKS, "Velara Dark Smooth Bricks");
        add(ModBlocks.VELARA_GEMMED_BLOCK, "Velara Gemmed Block");
        add(ModBlocks.VELARA_SAND, "Velara Sand");
        add(ModBlocks.VELARA_STAIRS, "Velara Stairs");
        add(ModBlocks.VELVET_ORNATE_PILLAR, "Velvet Ornate Pillar");
        add(ModBlocks.VELVET_ORNATE_BRICKS, "Velvet Ornate Bricks");
        add(ModBlocks.WENDARR_BRICKS, "Wendarr Bricks");
        add(ModBlocks.WENDARR_DARK_SMOOTH_BRICKS, "Wendarr Dark Smooth Bricks");
        add(ModBlocks.WENDARR_GEMMED_BLOCK, "Wendarr Gemmed Block");
        add(ModBlocks.WENDARR_JEWELED_BLOCK, "Wendarr Jeweled Block");
        add(ModBlocks.WENDARR_SAND, "Wendarr Sand");
        add(ModBlocks.YELLOW_CARDBOARD_BOX, "Yellow Cardboard Box");
        add(ModBlocks.DECO_SCAVENGER_ALTAR_BLOCK, "Deco Scavenger Altar");
        add(ModBlocks.DECO_OBELISK_BLOCK, "Deco Obelisk");
        add(ModBlocks.DECO_LODESTONE_BLOCK, "Deco Lodestone");
        add(ModBlocks.DECO_MONOLITH_BLOCK, "Deco Brazier");
        add(ModBlocks.SURVIVAL_MOB_BARRIER, "Mob Barrier");
        add(ModBlocks.FRACTURED_OBELISK, "Fractured Obelisk");
        add(ModBlocks.MONOLITH_CONTROLLER, "Monolith Controller");
        add(ModBlocks.NULLITE_ORE, "Nullite Ore");
        add(ModBlocks.DECO_GRID_GATEWAY_BLOCK, "Deco Grid Gateway");
        add(ModBlocks.VAULT_PALLADIUM, "Vault Palladium");
        add(ModBlocks.XL_BACKPACK, "Beeg Backpack");
        add(ModBlocks.VAULT_IRIDIUM, "Vault Iridium");
        add(ModBlocks.OMEGA_POG_BLOCK, "Block of Omega Pog");
        add(ModBlocks.ECHO_POG_BLOCK, "Block of Echo Pog");
        add(ModBlocks.GEM_POG_BLOCK, "Block of Pog");
        add(ModBlocks.DECO_IDONA_ALTAR_BLOCK, "God Altar (Idona - Decorative)");
        add(ModBlocks.DECO_VELARA_ALTAR_BLOCK, "God Altar (Velara - Decorative)");
        add(ModBlocks.DECO_WENDARR_ALTAR_BLOCK, "God Altar (Wendarr - Decorative)");
        add(ModBlocks.DECO_TENOS_ALTAR_BLOCK, "God Altar (Tenos - Decorative)");
        // add(ModBlocks.PROTECT_VILLAGER_CONTROLLER, "Protect The Villager Controller");
        // add(ModBlocks.PROTECT_VILLAGER_CONTROLLER_PROXY, "Protect The Villager Proxy");

        add("container.vault.power", "Powers");

        add(ModItems.GEM_BOX, "Gem Box");
        add(ModItems.SUPPLY_BOX, "Supply Box");
        add(ModItems.AUGMENT_BOX, "Augment Box");
        add(ModItems.INSCRIPTION_BOX, "Inscription Box");
        add(ModItems.OMEGA_BOX, "Omega Box");
        add(ModItems.ONE_UP_MUSHROOM, "1-UP Mushroom");
        add(ModItems.ORB_FRAME, "Orb Frame");
        add(ModItems.POWER_CRYSTAL, "Power Crystal");
        add(ModItems.POWER_DUST, "Power Dust");
        add(ModItems.POWER_ORB, "Skill Orb");
        add(ModItems.POWER_SHARD, "Power Shard");
        add(ModItems.SKILL_ESSENCE, "Skill Essence");
        add(ModItems.SKILL_SHARD, "Skill Shard");
        add(ModItems.SUPER_MUSHROOM, "Super Mushroom");
        add(ModItems.VAULT_NECROMANCER_EGG, "Vault Necromancer Spawn Egg");
        add(ModItems.CATALYST_BOX, "Catalyst Box");
        add(ModItems.CATALYST_AMPLIFYING, "Catalyst of Amplification");
        add(ModItems.CATALYST_FOCUSING, "Catalyst of Focus");
        add(ModItems.CATALYST_STABILITY, "Catalyst of Stability");
        add(ModItems.CATALYST_TEMPORAL, "Catalyst of Haste");
        add(ModItems.CATALYST_UNSTABLE, "Catalyst of Instability");
        add(ModItems.ENIGMA_EGG, "Enigma Egg");
        add(ModItems.CHROMATIC_GOLD_INGOT, "Chromatic Gold Ingot");
        add(ModItems.CHROMATIC_GOLD_NUGGET, "Chromatic Gold Nugget");
        add(ModItems.DAMAGE_CORE, "Damage Core");
        add(ModItems.DECO_POTION, "Deco Potion");
        add(ModItems.DIAMOND_RING, "Diamond Ring");
        add(ModItems.DRAGON_FRUIT, "Dragon Fruit");
        add(ModItems.EMPOWERED_FUNDAMENTAL_FOCUS, "Empowered Fundamental Focus");
        add(ModItems.FRACTURE_CORE, "Fracture Core");
        add(ModItems.INGREDIENT_TEMPLATE, "Ingredient Template");
        add(ModItems.ROTTEN_HEART, "Rotten Heart");
        add(ModItems.ROTTEN_APPLE, "Rotten Apple");
        add(ModItems.VERDANT_GLOBULE, "Verdant Globule");
        add(ModItems.ERRATIC_EMBER, "Erratic Ember");
        add(ModItems.REFINED_POWDER, "Refined Powder");
        add(ModItems.AURIC_CRYSTAL, "Auric Crystal");
        add(ModItems.CRYSTAL_SEAL_UNHINGED, "Seal of the Psychopath");
        add(ModItems.CRYSTAL_SEAL_DOOMSAYER, "Seal of the Doomsayer");
        add(ModItems.CRYSTAL_SEAL_SPIRITS, "Seal of the Exorcist");
        add(ModItems.CRYSTAL_SEAL_ENCHANTER, "Seal of the Enchanter");
        add(ModItems.CRYSTAL_SEAL_TITAN, "Seal of the Titan");
        add(ModItems.PLUSHIE, "Vault Plushie");
        add(ModItems.LOOT_SACK, "Vault Sack");
        add(ModItems.RANG, "Vaultarang");
        add("item.the_vault.tool.ravager", "Ravager");
        add("item.the_vault.tool.raker", "Raker");
        add("item.the_vault.tool.none", "Stick");
        add(ModItems.ZEPHYR_CHARM, "Zephyr Charm");
        add("item.the_vault.scavenger_benitoite_gemstone", "Benitoite Gemstone");
        add("item.the_vault.scavenger_wutodic_gemstone", "Wutodic Gemstone");
        add("item.the_vault.scavenger_echoing_gemstone", "Echoing Gemstone");
        add("item.the_vault.scavenger_pogging_gemstone", "Pogging Gemstone");
        add("item.the_vault.scavenger_ender_heart", "Enderman Heart");
        add("item.the_vault.scavenger_enderman_eye", "Enderman Eye");
        add("item.the_vault.scavenger_ender_crystal", "Ender Crystal");
        add("item.the_vault.scavenger_ender_artifact", "Ender Artifact");
        add(ModItems.ALTAR_DECATALYZER, "Altar Recatalyzer");
        add(ModItems.EXPERTISE_ORB_ITEM, "Expertise Orb");
        add(iskallia.vault.init.ModItems.SKILL_ORB, "Skill Orb");
        add(ModItems.CHROMATIC_IRON_ANGEL_RING, "Chromatic Iron Angel Ring");
        add(ModItems.CHROMATIC_STEEL_ANGEL_RING, "Chromatic Steel Angel Ring");
        add(ModItems.CHROMATIC_GOLD_ANGEL_RING, "Chromatic Gold Angel Ring");
        add(ModItems.BLACK_CHROMATIC_STEEL_ANGEL_RING, "Black Chromatic Steel Angel Ring");
        add(ModItems.PRISMATIC_ANGEL_RING, "Prismatic Angel Ring");
        add(ModItems.RUINED_ESSENCE, "Ruined Essence");
        add(ModItems.NULLITE_FRAGMENT, "Nullite Fragment");
        add(ModItems.NULLITE_CRYSTAL, "Nullite Crystal");
        add(ModItems.OBELISK_RESONATOR, "Obelisk Resonator");
        add(ModEntities.HATURKIN, "Haturkin");
        add(ModItems.WOLD_EGG, "Wold Spawn Egg");
        add(ModItems.BOOGIEMAN_EGG, "Boogieman Spawn Egg");
        add(ModItems.MONSTER_EYE_EGG, "Monster Eye Spawn Egg");
        add(ModItems.ROBOT_EGG, "Robot Spawn Egg");
        add(ModItems.BLUE_BLAZE_EGG, "Blue Blaze Spawn Egg");
        add(ModItems.FRENZY_CAPSTONE, "Frenzy Capstone");
        add(ModItems.PROSPEROUS_CAPSTONE, "Prosperous Capstone");
        add(ModItems.ALL_SEEING_EYE_CAPSTONE, "All Seeing Eye Capstone");
        add(ModItems.VENDOOR_CAPSTONE, "Vendoors Capstone");
        add(ModItems.ENCHANTED_CAPSTONE, "Enchanted Capstone");
        add(ModItems.MYTHIC_CAPSTONE, "Mythic Capstone");
        add(ModItems.REPAIR_AUGMENTER, "Repair Augmenter");
        add(ModItems.CRYSTAL_REINFORCEMENT, "Crystal Reinforcement");
        add(ModItems.RESONATING_REINFORCEMENT, "Resonating Reinforcement");
        add(ModItems.STYLISH_FOCUS, "Stylish Focus");
        add(ModItems.CHISELING_FOCUS, "Chiseling Focus");
        add(ModItems.VAULT_ROCK_CANDY, "Vault Rock Candy");
        add(ModItems.HASTY_POMEGRANATE, "Hasty Pomegranate");
        add(ModItems.WISDOM_FRUIT, "Wisdom Fruit");
        add(ModItems.UBER_CHAOS_CATALYST, "Unhinged Vault Rock");
        add(ModItems.VAULTAR_BOX, "Vaultar Box");
        add(ModItems.VAULT_DECO_SCROLL, "Vault Deco Scroll");
        add(ModItems.EXTRAORDINARY_POG_PRISM, "Extraordinary Pog Prism");
        add(ModItems.HEART_OF_CHAOS, "Heart of Chaos");
        add(ModItems.ARCANE_ESSENCE, "Arcane Essence");
        add(ModItems.ARCANE_SHARD, "Arcane Shard");
        add(ModItems.POG_PRISM, "Pog Prism");
        add(ModItems.SMASHED_VAULT_GEM, "Smashed Vault Gem");
        add(ModItems.SMASHED_VAULT_GEM_CLUSTER, "Smashed Vault Gem Cluster");
        add(ModItems.WOLD_STAR_CHUNK, "Wold Star Chunk");
        add(ModItems.WOLD_STAR, "Wold Star");
        add(ModItems.GEM_REAGENT_ASHIUM, "Gem Reagent: Ashium");
        add(ModItems.GEM_REAGENT_BOMIGNITE, "Gem Reagent: Bomignite");
        add(ModItems.GEM_REAGENT_ISKALLIUM, "Gem Reagent: Iskallium");
        add(ModItems.GEM_REAGENT_XENIUM, "Gem Reagent: Xeenium");
        add(ModItems.GEM_REAGENT_SPARKLETINE, "Gem Reagent: Sparkletine");
        add(ModItems.GEM_REAGENT_GORGINITE, "Gem Reagent: Gorginite");
        add(ModItems.GEM_REAGENT_TUBIUM, "Gem Reagent: Tubium");
        add(ModItems.GEM_REAGENT_PETEZANITE, "Gem Reagent: Petezanite");
        add(ModItems.GEM_REAGENT_UPALINE, "Gem Reagent: Upaline");
        add(ModItems.IDONA_DAGGER, "Idonian Sacrificial Dagger");
        add(ModItems.VELARA_APPLE, "Velaran Emerald Apple");
        add(ModItems.WENDARR_GEM, "Wendarrian Focus Gem");
        add(ModItems.TOME_OF_TENOS, "Tome of Tenos");
        add(ModItems.POLTERGEIST_PLUM, "Poltergeist Plum");
        add(ModItems.CRYSTAL_SEAL_ZEALOT, "Seal of the Zealot");
        add(ModItems.ECCENTRIC_FOCUS, "Eccentric Focus");
        add(ModItems.XL_BACKPACK, "Beeg Backpack");
        add(ModItems.RESEARCH_TOKEN, "Research Token");
        add("item.the_vault.trident", "Vault Trident");
        add("item.the_vault.battlestaff", "Vault Battlestaff");
        add(ModItems.ETCHED_VAULT_LAYOUT, "Etched Vault Layout");
        add(ModItems.BLAZING_FOCUS, "Blazing Focus");
        add("item.the_vault.tool.material.nullite", "Nullite");
        add(ModItems.CRYSTAL_SEAL_ALCHEMY, "Seal of the Alchemist");
        add(ModItems.SCAVENGER_POUCH_ITEM, "Scavenger Pouch");

        add("itemGroup.woldsvaults", "Wold's Vaults");

        add("key.woldsvaults.open_leaderboard", "Open Leaderboard");
        add("key.woldsvaults.toggle_zephyr", "Toggle Zephyr's Grace");
        add("key.category.woldsvaults", "Wold's Vaults");
        add("key.woldsvaults.category", "Wold's Vaults");
        add("key.the_vault.quickselect.blade_frenzy",  "Select and use ability: Blade Frenzy");
        add("key.the_vault.quickselect.idonas_barrage",  "Select and use ability: Idona's Barrage");
        add("key.the_vault.quickselect.legacy_mana_shield",  "Select and use ability: Legacy Shield Mana");
        add("key.the_vault.quickselect.shield_wall",  "Select and use ability: Shield Wall");
        add("key.the_vault.quickselect.zephyr_grace",  "Select and use ability: Zephyr");

        add("the_vault.gear_modification.improve_implicit.all_max", "All implicit modifiers are already at their maximum value");
        add("the_vault.gear_modification.improve_implicit.description", "Improve a random implicit modifier");
        add("the_vault.gear_modification.add_unusual_modifier.description", "Add unusual modifier");
        add("the_vault.gear_modification.add_unusual_modifier.full", "You cannot add more unusual modifiers to this gear piece");
        add("the_vault.gear_modification.add_unusual_modifier.no_modifiers", "No additional modifiers available");
        add("the_vault.gear_modification.unfreeze_all.description", "Unfreeze all Frozen modifiers");
        add("the_vault.gear_modification.unfreeze_all.no_modifiers", "There are no frozen modifiers to unfreeze");
        add("the_vault.gear_modification.tab.mythical", "Mythical");

        add("create.item_attributes.ancient_companion_relic_modifier_count_plural", "is an Ancient Companion Relic with at least %2$s \"%1$s\" modifiers");
        add("create.item_attributes.ancient_companion_relic_modifier_count_plural.inverted", "isn't an Ancient Companion Relic with at least %2$s \"%1$s\" modifiers");
        add("create.item_attributes.ancient_companion_relic_modifier_count_single", "is an Ancient Companion Relic with a \"%1$s\" modifier");
        add("create.item_attributes.ancient_companion_relic_modifier_count_single.inverted", "isn't an Ancient Companion Relic with a \"%1$s\" modifier");
        add("create.item_attributes.antique_name", "is a \"%1$s\" Antique");
        add("create.item_attributes.antique_name.inverted", "isn't a \"%1$s\" Antique");
        add("create.item_attributes.deck_core_category", "has deck-core category \"%1$s\"");
        add("create.item_attributes.deck_core_category.inverted", "doesn't have deck-core category \"%1$s\"");
        add("create.item_attributes.deck_core_slot_count", "affects exactly %1$s deck slots");
        add("create.item_attributes.deck_core_slot_count.inverted", "doesn't affect exactly %1$s deck slots");
        add("create.item_attributes.deck_core_strength", "has at least %1$s%% deck-core strength");
        add("create.item_attributes.deck_core_strength.inverted", "has less than %1$s%% deck-core strength");
        add("create.item_attributes.deck_core_target", "targets \"%1$s\" cards");
        add("create.item_attributes.deck_core_target.inverted", "doesn't target \"%1$s\" cards");
        add("create.item_attributes.deck_core_tier", "is a %1$s Deck Core");
        add("create.item_attributes.deck_core_tier.inverted", "isn't a %1$s Deck Core");
        add("create.item_attributes.deck_core_type", "is a \"%1$s\" Deck Core");
        add("create.item_attributes.deck_core_type.inverted", "isn't a \"%1$s\" Deck Core");
        add("create.item_attributes.has_unusual", "has an unusual modifier");
        add("create.item_attributes.has_unusual.inverted", "doesn't have an unusual modifier");
        add("create.item_attributes.is_greed_catalyst", "is a greed catalyst");
        add("create.item_attributes.is_greed_catalyst.inverted", "is not a greed catalyst");
        add("create.item_attributes.is_super_catalyst", "is a super catalyst");
        add("create.item_attributes.is_super_catalyst.inverted", "is not a super catalyst");
        add("create.item_attributes.is_super_inscription", "is a super inscription");
        add("create.item_attributes.is_super_inscription.inverted", "is not a super inscription");
        add("create.item_attributes.unusual_prefix", "has an unusual \"%1$s\" prefix");
        add("create.item_attributes.unusual_prefix.inverted", "doesn't have an unusual \"%1$s\" prefix");
        add("create.item_attributes.unusual_suffix", "has an unusual \"%1$s\" suffix");
        add("create.item_attributes.unusual_suffix.inverted", "doesn't have an unusual \"%1$s\" suffix");
        add("create.item_attributes.vault_doll_completed", "is a completed Vault Doll");
        add("create.item_attributes.vault_doll_completed.inverted", "is not a completed Vault Doll");

        add("woldsvaults.subtitle.saferspaces_proc", "Safer Spaces activated!");
        add("woldsvaults.portal.decay", "§o§5You feel something decaying....");
        add("woldsvaults.portal.login", "§oA strong presence is being emitted...");
        add("woldsvaults.portal.tier.a", "§3You sense a strong energy in %s. (A-Tier Vault)");
        add("woldsvaults.portal.tier.b", "§3You sense a dangerous energy in %s. (B-Tier Vault)");
        add("woldsvaults.portal.tier.c", "§3You sense a rising energy in %s. (C-Tier Vault)");
        add("woldsvaults.portal.tier.d", "§3You sense a steady energy in %s. (D-Tier Vault)");
        add("woldsvaults.portal.tier.e", "§3You sense a faint energy in %s. (E-Tier Vault)");
        add("woldsvaults.portal.tier.s", "§3You sense a brutal energy in %s. (S-Tier Vault)");
        add("woldsvaults.portal.tier.s.decay", "§o§5The brutal Woldsvault in %s decays and closes.");
        add("woldsvaults.portal.tier.s.login", "§oA brutal Woldsvault presence is still open in %s.");
        add("woldsvaults.portal.tier.splus", "§3You sense a crushing energy in %s. (S+-Tier Vault)");
        add("woldsvaults.portal.tier.splusplus", "§3You sense an overwhelming energy in %s. (S++-Tier Vault)");
        add("woldsvaults.portal.tier.splusplus.decay", "§o§5The overwhelming Woldsvault in %s decays and closes.");
        add("woldsvaults.portal.tier.splusplus.login", "§oAn overwhelming Woldsvault presence is still open in %s.");

        add("screen.woldsvaults.Woldsvault_gui", "Woldsvault GUI");
        add("screen.woldsvaults.OverworldVault_gui", "Overvaults GUI");
        add("screen.woldsvaults.leaderboard", "Â§lÂ§nLeaderboard");
        add("text.leaderboard.bonus_vault_time_player", "Your current Bonus Vault Time: ");
        add("text.leaderboard.entry", "#%d | %s | Contributions: %s");
        add("text.leaderboard.event_id", "Â§eEvent type:Â§r %s");
        add("text.leaderboard.event_info", "Â§e--- Event Info ---");
        add("text.leaderboard.event_time_remaining", "Â§eEvent ends in:Â§r %dd %dh %dm %ds");
        add("text.leaderboard.global_time_increase", "Total Server Bonus Vault Time: ");
        add("text.leaderboard.missing_user", "???");
        add("text.leaderboard.no_event_scheduled", "Â§cNo Event Scheduled!");
        add("text.leaderboard.own_placement", "Â§e--- Your Position ---");
        add("text.leaderboard.scheduled_event", "Â§eEvent scheduled in:Â§r %s");
        add("text.leaderboard.total_contributions", "Total Server Contributed Crystals: ");

        add("vault_objective.woldsvaults.corrupted", "Corrupted ");
        add("vault_objective.woldsvaults.corrupted_exit", "Find an escape.");
        add("vault_objective.woldsvaults.corrupted_shatter", "You sense a portal shattering");
        add("vault_objective.woldsvaults.corrupted_complete", "Vault Completed!");
        add("vault_objective.woldsvaults.corrupted_fruit_disable", "Seems pointless...");

        add("util.woldsvaults.objective_text", "Objective: ");
        add("util.woldsvaults.vault_modifier_added", "%1$s was added to the Vault!");
        add("util.woldsvaults.timed_modifier_added", "%1$s added %2$s to the Vault for %3$s seconds!");

        REGISTERED_LANGUAGE_KEYS.forEach(this::add);

        ModBlocks.CUSTOM_VAULT_CRATES.forEach((s, crateBlock) -> {
            add(crateBlock, StringUtils.convertToTitleCase(s) + " Vault Crate");
        });

    }

    public static final LinkedHashMap<String, String> REGISTERED_LANGUAGE_KEYS = new LinkedHashMap<>();
}
