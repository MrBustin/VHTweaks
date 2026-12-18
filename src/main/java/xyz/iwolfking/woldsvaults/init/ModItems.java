package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.VaultMod;
import iskallia.vault.item.*;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.IForgeRegistry;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackItem;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.items.*;

import xyz.iwolfking.woldsvaults.items.BasicItem;
import xyz.iwolfking.woldsvaults.items.alchemy.AlchemyIngredientItem;
import xyz.iwolfking.woldsvaults.items.alchemy.CatalystItem;
import xyz.iwolfking.woldsvaults.items.alchemy.DecoPotionItem;
import xyz.iwolfking.woldsvaults.items.fruits.*;
import xyz.iwolfking.woldsvaults.items.gear.*;
import xyz.iwolfking.woldsvaults.items.rings.*;

import java.util.Random;

import static iskallia.vault.init.ModItems.GEAR_GROUP;
import xyz.iwolfking.woldsvaults.items.ColoredVelvetBedItem;
import xyz.iwolfking.woldsvaults.items.LootStatueBlockItem;
import xyz.iwolfking.woldsvaults.items.PowerCrystal;
import xyz.iwolfking.woldsvaults.items.PowerOrb;
import xyz.iwolfking.woldsvaults.items.RaidPlaqueBlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

@Mod.EventBusSubscriber(modid = "woldsvaults", bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModItems {
    public static Random rand = new Random();
    public static ItemVaultCrystalSeal CRYSTAL_SEAL_UNHINGED;
    public static ItemVaultCrystalSeal CRYSTAL_SEAL_ALCHEMY;

    public static ItemVaultCrystalSeal CRYSTAL_SEAL_SPIRITS;
    public static ItemVaultCrystalSeal CRYSTAL_SEAL_ENCHANTER;

    public static ItemVaultCrystalSeal CRYSTAL_SEAL_TITAN;
    public static ItemVaultCrystalSeal CRYSTAL_SEAL_DOOMSAYER;
    public static ItemVaultCrystalSeal CRYSTAL_SEAL_ZEALOT;
    public static VaultBattleStaffItem BATTLESTAFF;

    public static VaultTridentItem TRIDENT;
    public static VaultPlushieItem PLUSHIE;
    public static VaultLootSackItem LOOT_SACK;

    //vaultarang
    public static VaultRangItem RANG;

    public static LootableItem GEM_BOX;
    public static LootableItem SUPPLY_BOX;
    public static LootableItem AUGMENT_BOX;
    public static LootableItem INSCRIPTION_BOX;
    public static LootableItem OMEGA_BOX;
    public static LootableItem CATALYST_BOX;
    public static LootableItem ENIGMA_EGG;
    public static LootableItem VAULTAR_BOX;

    public static BasicScavengerItem BENITOITE_GEMSTONE;
    public static BasicScavengerItem WUTODIC_GEMSTONE;
    public static BasicScavengerItem ECHOING_GEMSTONE;
    public static BasicScavengerItem POGGING_GEMSTONE;
    public static BasicScavengerItem ENDER_HEART;
    public static BasicScavengerItem ENDER_EYE;
    public static BasicScavengerItem ENDER_CRYSTAL;
    public static BasicScavengerItem ENDER_ARTIFACT;
    public static ItemScavengerPouch SCAVENGER_POUCH_ITEM;

    public static BasicMobEggItem WOLD_EGG;
    public static BasicMobEggItem VAULT_NECROMANCER_EGG;
    public static BasicMobEggItem BOOGIEMAN_EGG;
    public static BasicMobEggItem MONSTER_EYE_EGG;
    public static BasicMobEggItem ROBOT_EGG;
    public static BasicMobEggItem BLUE_BLAZE_EGG;

    public static AltarResetItem ALTAR_DECATALYZER;

    //Angel Rings
    public static BasicItem DIAMOND_RING;
    public static ChromaticIronAngelRing CHROMATIC_IRON_ANGEL_RING;
    public static ChromaticGoldAngelRing CHROMATIC_GOLD_ANGEL_RING;
    public static ChromaticSteelAngelRing CHROMATIC_STEEL_ANGEL_RING;
    public static BlackChromaticSteelAngelRing BLACK_CHROMATIC_STEEL_ANGEL_RING;
    public static PrismaticAngelRing PRISMATIC_ANGEL_RING;

    //Orbs
    public static ExpertiseOrbItem EXPERTISE_ORB_ITEM;

    public static BasicItem FRENZY_CAPSTONE;
    public static BasicItem PROSPEROUS_CAPSTONE;
    public static BasicItem ALL_SEEING_EYE_CAPSTONE;
    public static BasicItem ENCHANTED_CAPSTONE;
    public static BasicItem MYTHIC_CAPSTONE;

    public static BasicItem VENDOOR_CAPSTONE;
    public static BasicItem REPAIR_AUGMENTER;
    public static BasicItem CRYSTAL_REINFORCEMENT;
    public static BasicItem RESONATING_REINFORCEMENT;
    public static BasicItem STYLISH_FOCUS;
    public static BasicItem UBER_CHAOS_CATALYST;
    public static ToolModifierNullifyingItem CHISELING_FOCUS;
    public static AirMobilityItem ZEPHYR_CHARM;
    public static BasicFoodItem VAULT_ROCK_CANDY;

    public static AlchemyIngredientItem ROTTEN_HEART;
    public static AlchemyIngredientItem ROTTEN_APPLE;
    public static AlchemyIngredientItem VERDANT_GLOBULE;
    public static AlchemyIngredientItem ERRATIC_EMBER;
    public static AlchemyIngredientItem REFINED_POWDER;
    public static AlchemyIngredientItem AURIC_CRYSTAL;
    public static BasicItem INGREDIENT_TEMPLATE;
    public static DecoPotionItem DECO_POTION;
    public static CatalystItem CATALYST_STABILITY;
    public static CatalystItem CATALYST_AMPLIFYING;
    public static CatalystItem CATALYST_FOCUSING;
    public static CatalystItem CATALYST_TEMPORAL;
    public static CatalystItem CATALYST_UNSTABLE;

    public static BasicItem CHROMATIC_GOLD_NUGGET;
    public static BasicItem CHROMATIC_GOLD_INGOT;
    public static BasicItem SMASHED_VAULT_GEM;
    public static BasicItem SMASHED_VAULT_GEM_CLUSTER;
    public static BasicItem WOLD_STAR_CHUNK;
    public static BasicItem WOLD_STAR;
    public static BasicItem POG_PRISM;
    public static BasicItem VAULT_DECO_SCROLL;
    public static BasicItem ARCANE_ESSENCE;
    public static BasicItem ARCANE_SHARD;
    public static BasicItem EXTRAORDINARY_POG_PRISM;
    public static BasicItem HEART_OF_CHAOS;
    public static BasicItem GEM_REAGENT_ASHIUM;
    public static BasicItem GEM_REAGENT_BOMIGNITE;
    public static BasicItem GEM_REAGENT_UPALINE;
    public static BasicItem GEM_REAGENT_ISKALLIUM;
    public static BasicItem GEM_REAGENT_GORGINITE;
    public static BasicItem GEM_REAGENT_PETEZANITE;
    public static BasicItem GEM_REAGENT_XENIUM;
    public static BasicItem GEM_REAGENT_SPARKLETINE;
    public static BasicItem GEM_REAGENT_TUBIUM;

    //Zealot items
    public static BasicItem TOME_OF_TENOS;
    public static BasicItem VELARA_APPLE;
    public static BasicItem IDONA_DAGGER;
    public static BasicItem WENDARR_GEM;

    public static LayoutModificationItem ETCHED_VAULT_LAYOUT;
    public static ResearchTokenItem RESEARCH_TOKEN;

    //Backpack?
    public static BackpackItem XL_BACKPACK;

    //Fruit
    public static DragonFruitItem DRAGON_FRUIT;
    public static PoltergeistPlum POLTERGEIST_PLUM;
    public static HastyPomegranteItem HASTY_POMEGRANATE;
    public static WisdomFruitItem WISDOM_FRUIT;
    public static OneUpMushroomItem ONE_UP_MUSHROOM;
    public static SuperMushroomItem SUPER_MUSHROOM;

    //Focus
    public static BasicItem BLAZING_FOCUS;
    public static BasicItem ECCENTRIC_FOCUS;
    public static BasicItem EMPOWERED_FUNDAMENTAL_FOCUS;
    public static BasicItem ORB_FRAME;
    public static BasicItem SKILL_ESSENCE;
    public static BasicItem SKILL_SHARD;

    public static DecayingItem RUINED_ESSENCE;
    public static LocatorItem OBELISK_RESONATOR;
    public static BasicItem NULLITE_FRAGMENT;
    public static BasicItem NULLITE_CRYSTAL;

    public static PowerCrystal POWER_CRYSTAL;
    public static PowerOrb POWER_ORB;
    public static BasicItem DAMAGE_CORE;
    public static BasicItem FRACTURE_CORE;
    public static LootStatueBlockItem LOOT_STATUE_VAULT;
    public static LootStatueBlockItem LOOT_STATUE_GIFT;
    public static LootStatueBlockItem LOOT_STATUE_GIFT_MEGA;
    public static LootStatueBlockItem LOOT_STATUE_ARENA;
    public static BasicItem SHIELD;
    public static RaidPlaqueBlockItem RAID_PLAQUE_BLOCK_ITEM;
    public static BasicItem POWER_DUST;
    public static BasicItem POWER_SHARD;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_WHITE;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_ORANGE;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_MAGENTA;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_LIGHT_BLUE;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_YELLOW;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_LIME;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_PINK;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_GRAY;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_LIGHT_GRAY;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_CYAN;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_PURPLE;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_BLUE;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_BROWN;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_GREEN;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_RED;
    public static ColoredVelvetBedItem VELVET_BED_ITEM_BLACK;


    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        CRYSTAL_SEAL_UNHINGED = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_unhinged"));
        CRYSTAL_SEAL_ALCHEMY = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_alchemy"));
        CRYSTAL_SEAL_SPIRITS = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_spirits"));
        CRYSTAL_SEAL_ENCHANTER = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_enchanter"));
        CRYSTAL_SEAL_TITAN = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_titan"));
        CRYSTAL_SEAL_DOOMSAYER = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_doomsayer"));
        CRYSTAL_SEAL_ZEALOT = new ItemVaultCrystalSeal(WoldsVaults.id("crystal_seal_zealot"));
        BATTLESTAFF =  new VaultBattleStaffItem(VaultMod.id("battlestaff"), (new Item.Properties()).tab(GEAR_GROUP).stacksTo(1));
        TRIDENT = new VaultTridentItem(VaultMod.id("trident"), (new Item.Properties()).tab(GEAR_GROUP).stacksTo(1));
        PLUSHIE = new VaultPlushieItem(VaultMod.id("plushie"), (new Item.Properties()).tab(GEAR_GROUP).stacksTo(1));
        LOOT_SACK = new VaultLootSackItem(VaultMod.id("loot_sack"), (new Item.Properties()).tab(GEAR_GROUP).stacksTo(1));
        RANG = new VaultRangItem(VaultMod.id("rang"), (new Item.Properties()).tab(GEAR_GROUP).stacksTo(1));
        GEM_BOX = new LootableItem(WoldsVaults.id("gem_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.GEM_BOX.POOL.getRandom(rand).generateItemStack()));
        SUPPLY_BOX = new LootableItem(WoldsVaults.id("supply_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.SUPPLY_BOX.POOL.getRandom(rand).generateItemStack()));
        AUGMENT_BOX = new LootableItem(WoldsVaults.id("augment_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.AUGMENT_BOX.POOL.getRandom(rand).generateItemStack()));
        INSCRIPTION_BOX = new LootableItem(WoldsVaults.id("inscription_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.INSCRIPTION_BOX.POOL.getRandom(rand).generateItemStack()));
        OMEGA_BOX = new LootableItem(WoldsVaults.id("omega_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.OMEGA_BOX.POOL.getRandom(rand).generateItemStack()));
        CATALYST_BOX = new LootableItem(WoldsVaults.id("catalyst_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.CATALYST_BOX.POOL.getRandom(rand).generateItemStack()));
        ENIGMA_EGG = new LootableItem(WoldsVaults.id("enigma_egg"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.ENIGMA_EGG.POOL.getRandom(rand).generateItemStack()));
        VAULTAR_BOX = new LootableItem(WoldsVaults.id("vaultar_box"), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS), () -> (ModConfigs.VAULTAR_BOX.POOL.getRandom(rand).generateItemStack()));
        BENITOITE_GEMSTONE = new BasicScavengerItem("benitoite_gemstone");
        WUTODIC_GEMSTONE = new BasicScavengerItem("wutodic_gemstone");
        ECHOING_GEMSTONE = new BasicScavengerItem("echoing_gemstone");
        POGGING_GEMSTONE = new BasicScavengerItem("pogging_gemstone");
        ENDER_HEART = new BasicScavengerItem("ender_heart");
        ENDER_ARTIFACT = new BasicScavengerItem("ender_artifact");
        ENDER_CRYSTAL = new BasicScavengerItem("ender_crystal");
        ENDER_EYE = new BasicScavengerItem("enderman_eye");
        DRAGON_FRUIT = new DragonFruitItem(WoldsVaults.id("dragon_fruit"));
        ONE_UP_MUSHROOM = new OneUpMushroomItem(WoldsVaults.id("one_up_mushroom"));
        SUPER_MUSHROOM = new SuperMushroomItem(WoldsVaults.id("super_mushroom"));

        WOLD_EGG = new BasicMobEggItem(WoldsVaults.id("wold_spawn_egg"), () -> ModEntities.WOLD, 1447446, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        VAULT_NECROMANCER_EGG = new BasicMobEggItem(WoldsVaults.id("vault_necromancer_spawn_egg"), () -> ModEntities.VAULT_NECROMANCER, 9804699, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        BOOGIEMAN_EGG = new BasicMobEggItem(WoldsVaults.id("boogieman_spawn_egg"), () -> iskallia.vault.init.ModEntities.BOOGIEMAN, 333333, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        MONSTER_EYE_EGG = new BasicMobEggItem(WoldsVaults.id("monster_eye_spawn_egg"), () -> iskallia.vault.init.ModEntities.MONSTER_EYE, 333333, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        ROBOT_EGG = new BasicMobEggItem(WoldsVaults.id("robot_spawn_egg"), () -> iskallia.vault.init.ModEntities.ROBOT, 333333, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        BLUE_BLAZE_EGG = new BasicMobEggItem(WoldsVaults.id("blue_blaze_spawn_egg"), () -> iskallia.vault.init.ModEntities.BLUE_BLAZE, 333333, DyeColor.GRAY.getId(), (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));

        ALTAR_DECATALYZER = new AltarResetItem(WoldsVaults.id("altar_recatalyzer"), (new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS).rarity(Rarity.RARE)));
        CHROMATIC_IRON_ANGEL_RING = new ChromaticIronAngelRing();
        CHROMATIC_GOLD_ANGEL_RING= new ChromaticGoldAngelRing();
        CHROMATIC_STEEL_ANGEL_RING = new ChromaticSteelAngelRing();
        BLACK_CHROMATIC_STEEL_ANGEL_RING = new BlackChromaticSteelAngelRing();
        PRISMATIC_ANGEL_RING = new PrismaticAngelRing();
        EXPERTISE_ORB_ITEM = new ExpertiseOrbItem(WoldsVaults.id("expertise_orb"));
        FRENZY_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_frenzy"));
        PROSPEROUS_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_prosperous"));
        ALL_SEEING_EYE_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_all_seeing_eye"));
        ENCHANTED_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_enchanted"));
        VENDOOR_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_vendoors"));
        MYTHIC_CAPSTONE = new BasicItem(WoldsVaults.id("capstone_mythic"));
        REPAIR_AUGMENTER = new BasicItem(WoldsVaults.id("repair_augmenter"));
        CRYSTAL_REINFORCEMENT = new BasicItem(WoldsVaults.id("crystal_reinforcement"));
        RESONATING_REINFORCEMENT = new BasicItem(WoldsVaults.id("resonating_reinforcement"));
        STYLISH_FOCUS = new BasicItem(WoldsVaults.id("stylish_focus"));
        UBER_CHAOS_CATALYST = new BasicItem(WoldsVaults.id("uber_chaos_catalyst"));
        HASTY_POMEGRANATE = new HastyPomegranteItem(WoldsVaults.id("hasty_pomegranate"), 1200);
        WISDOM_FRUIT = new WisdomFruitItem(WoldsVaults.id("wisdom_fruit"));
        CHISELING_FOCUS = new ToolModifierNullifyingItem(WoldsVaults.id("chiseling_focus"));
        ZEPHYR_CHARM = new AirMobilityItem(WoldsVaults.id("zephyr_charm"));
        VAULT_ROCK_CANDY = new BasicFoodItem(WoldsVaults.id("vault_rock_candy"), (new FoodProperties.Builder()).alwaysEat().fast().nutrition(8).saturationMod(1.4F).build());
        ROTTEN_HEART = new AlchemyIngredientItem(WoldsVaults.id("rotten_heart"), AlchemyIngredientItem.AlchemyIngredientType.DEADLY);
        ROTTEN_APPLE = new AlchemyIngredientItem(WoldsVaults.id("rotten_apple"), AlchemyIngredientItem.AlchemyIngredientType.RUTHLESS);
        VERDANT_GLOBULE = new AlchemyIngredientItem(WoldsVaults.id("verdant_globule"), AlchemyIngredientItem.AlchemyIngredientType.NEUTRAL);
        ERRATIC_EMBER = new AlchemyIngredientItem(WoldsVaults.id("erratic_ember"), AlchemyIngredientItem.AlchemyIngredientType.VOLATILE);
        REFINED_POWDER = new AlchemyIngredientItem(WoldsVaults.id("refined_powder"), AlchemyIngredientItem.AlchemyIngredientType.REFINED);
        AURIC_CRYSTAL = new AlchemyIngredientItem(WoldsVaults.id("auric_crystal"), AlchemyIngredientItem.AlchemyIngredientType.EMPOWERED);
        INGREDIENT_TEMPLATE = new BasicItem(WoldsVaults.id("ingredient_template"));
        DECO_POTION = new DecoPotionItem(WoldsVaults.id("deco_potion"));
        CATALYST_STABILITY = new CatalystItem(WoldsVaults.id("catalyst_stability"), CatalystItem.CatalystType.STABILIZING);
        CATALYST_AMPLIFYING = new CatalystItem(WoldsVaults.id("catalyst_amplifying"), CatalystItem.CatalystType.AMPLIFYING);
        CATALYST_FOCUSING = new CatalystItem(WoldsVaults.id("catalyst_focusing"), CatalystItem.CatalystType.FOCUSING);
        CATALYST_TEMPORAL = new CatalystItem(WoldsVaults.id("catalyst_temporal"), CatalystItem.CatalystType.TEMPORAL);
        CATALYST_UNSTABLE = new CatalystItem(WoldsVaults.id("catalyst_unstable"), CatalystItem.CatalystType.UNSTABLE);
        CHROMATIC_GOLD_NUGGET = new BasicItem(WoldsVaults.id("chromatic_gold_nugget"));
        CHROMATIC_GOLD_INGOT = new BasicItem(WoldsVaults.id("chromatic_gold_ingot"));
        SMASHED_VAULT_GEM = new BasicItem(WoldsVaults.id("smashed_vault_gem"));
        SMASHED_VAULT_GEM_CLUSTER = new BasicItem(WoldsVaults.id("smashed_vault_gem_cluster"));
        WOLD_STAR_CHUNK = new BasicItem(WoldsVaults.id("wold_star_chunk"));
        WOLD_STAR = new BasicItem(WoldsVaults.id("wold_star"));
        POG_PRISM = new BasicItem(WoldsVaults.id("pog_prism"));
        DIAMOND_RING = new BasicItem(WoldsVaults.id("diamond_ring"));
        VAULT_DECO_SCROLL = new BasicItem(WoldsVaults.id("general_decor_scroll"));
        ARCANE_ESSENCE = new BasicItem(WoldsVaults.id("arcane_essence"));
        ARCANE_SHARD = new BasicItem(WoldsVaults.id("arcane_shard"));
        EXTRAORDINARY_POG_PRISM = new BasicItem(WoldsVaults.id("extraordinary_pog_prism"));
        HEART_OF_CHAOS = new BasicItem(WoldsVaults.id("heart_of_chaos"));
        GEM_REAGENT_ASHIUM = new BasicItem(WoldsVaults.id("gem_reagent_ashium"));
        GEM_REAGENT_BOMIGNITE = new BasicItem(WoldsVaults.id("gem_reagent_bomignite"));
        GEM_REAGENT_GORGINITE = new BasicItem(WoldsVaults.id("gem_reagent_gorginite"));
        GEM_REAGENT_PETEZANITE = new BasicItem(WoldsVaults.id("gem_reagent_petzanite"));
        GEM_REAGENT_ISKALLIUM = new BasicItem(WoldsVaults.id("gem_reagent_iskallium"));
        GEM_REAGENT_TUBIUM = new BasicItem(WoldsVaults.id("gem_reagent_tubium"));
        GEM_REAGENT_UPALINE = new BasicItem(WoldsVaults.id("gem_reagent_upaline"));
        GEM_REAGENT_XENIUM = new BasicItem(WoldsVaults.id("gem_reagent_xenium"));
        GEM_REAGENT_SPARKLETINE = new BasicItem(WoldsVaults.id("gem_reagent_sparkletine"));
        TOME_OF_TENOS = new BasicItem(WoldsVaults.id("tome_of_tenos"));
        IDONA_DAGGER = new BasicItem(WoldsVaults.id("idona_dagger"));
        VELARA_APPLE = new BasicItem(WoldsVaults.id("velara_apple"));
        WENDARR_GEM = new BasicItem(WoldsVaults.id("wendarr_gem"));
        POLTERGEIST_PLUM = new PoltergeistPlum(WoldsVaults.id("poltergeist_plum"));
        ETCHED_VAULT_LAYOUT = new LayoutModificationItem(ModCreativeTabs.WOLDS_VAULTS, WoldsVaults.id("etched_vault_layout"));
        RESEARCH_TOKEN = new ResearchTokenItem(WoldsVaults.id("research_token"));
        SCAVENGER_POUCH_ITEM = new ItemScavengerPouch(WoldsVaults.id("scavenger_pouch"));
        XL_BACKPACK = new BackpackItem(() -> 216, () -> 8, () -> ModBlocks.XL_BACKPACK, Item.Properties::fireResistant);
        XL_BACKPACK.setRegistryName(WoldsVaults.MOD_ID, "xl_backpack");
        BLAZING_FOCUS = new BasicItem(WoldsVaults.id("blazing_focus"));
        ECCENTRIC_FOCUS = new BasicItem(WoldsVaults.id("eccentric_focus"));
        EMPOWERED_FUNDAMENTAL_FOCUS = new BasicItem(WoldsVaults.id("empowered_fundamental_focus"));
        ORB_FRAME = new BasicItem(WoldsVaults.id("orb_frame"));
        SKILL_ESSENCE = new BasicItem(WoldsVaults.id("skill_essence"));
        SKILL_SHARD = new BasicItem(WoldsVaults.id("skill_shard"));
        RUINED_ESSENCE = new DecayingItem(WoldsVaults.id("ruined_essence"), 300);
        OBELISK_RESONATOR = new LocatorItem(WoldsVaults.id("obelisk_resonator"), ModBlocks.FRACTURED_OBELISK, 64);
        NULLITE_FRAGMENT = new BasicItem(WoldsVaults.id("nullite_fragment"));
        NULLITE_CRYSTAL = new BasicItem(WoldsVaults.id("nullite_crystal"));

        // Vault Additions Items
        POWER_CRYSTAL = new PowerCrystal(WoldsVaults.id("power_crystal"), new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS));
        POWER_ORB = new PowerOrb(WoldsVaults.id("power_orb"), new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS));
        DAMAGE_CORE = new BasicItem(WoldsVaults.id("damage_core"));
        FRACTURE_CORE = new BasicItem(WoldsVaults.id("fracture_core"));
        LOOT_STATUE_VAULT = new LootStatueBlockItem(WoldsVaults.id("loot_statue_vault"), ModBlocks.LOOT_STATUE_VAULT);
        LOOT_STATUE_GIFT = new LootStatueBlockItem(WoldsVaults.id("loot_statue_gift"), ModBlocks.LOOT_STATUE_GIFT);
        LOOT_STATUE_GIFT_MEGA = new LootStatueBlockItem(WoldsVaults.id("loot_statue_gift_mega"), ModBlocks.LOOT_STATUE_GIFT_MEGA);
        LOOT_STATUE_ARENA = new LootStatueBlockItem(WoldsVaults.id("loot_statue_arena"), ModBlocks.LOOT_STATUE_ARENA);
        SHIELD = new BasicItem(WoldsVaults.id("shield"));
        RAID_PLAQUE_BLOCK_ITEM = new RaidPlaqueBlockItem(WoldsVaults.id("raid_plaque"), ModBlocks.RAID_PLAQUE);
        POWER_DUST = new BasicItem(WoldsVaults.id("power_dust"));
        POWER_SHARD = new BasicItem(WoldsVaults.id("power_shard"));
        VELVET_BED_ITEM_WHITE = registerBedItem("colored_velvet_bed_white", ModBlocks.VELVET_BED_WHITE);
        VELVET_BED_ITEM_ORANGE = registerBedItem("colored_velvet_bed_orange", ModBlocks.VELVET_BED_ORANGE);
        VELVET_BED_ITEM_MAGENTA = registerBedItem("colored_velvet_bed_magenta", ModBlocks.VELVET_BED_MAGENTA);
        VELVET_BED_ITEM_LIGHT_BLUE = registerBedItem("colored_velvet_bed_light_blue", ModBlocks.VELVET_BED_LIGHT_BLUE);
        VELVET_BED_ITEM_YELLOW = registerBedItem("colored_velvet_bed_yellow", ModBlocks.VELVET_BED_YELLOW);
        VELVET_BED_ITEM_LIME = registerBedItem("colored_velvet_bed_lime", ModBlocks.VELVET_BED_LIME);
        VELVET_BED_ITEM_PINK = registerBedItem("colored_velvet_bed_pink", ModBlocks.VELVET_BED_PINK);
        VELVET_BED_ITEM_GRAY = registerBedItem("colored_velvet_bed_gray", ModBlocks.VELVET_BED_GRAY);
        VELVET_BED_ITEM_LIGHT_GRAY = registerBedItem("colored_velvet_bed_light_gray", ModBlocks.VELVET_BED_LIGHT_GRAY);
        VELVET_BED_ITEM_CYAN = registerBedItem("colored_velvet_bed_cyan", ModBlocks.VELVET_BED_CYAN);
        VELVET_BED_ITEM_PURPLE = registerBedItem("colored_velvet_bed_purple", ModBlocks.VELVET_BED_PURPLE);
        VELVET_BED_ITEM_BLUE = registerBedItem("colored_velvet_bed_blue", ModBlocks.VELVET_BED_BLUE);
        VELVET_BED_ITEM_BROWN = registerBedItem("colored_velvet_bed_brown", ModBlocks.VELVET_BED_BROWN);
        VELVET_BED_ITEM_GREEN = registerBedItem("colored_velvet_bed_green", ModBlocks.VELVET_BED_GREEN);
        VELVET_BED_ITEM_RED = registerBedItem("colored_velvet_bed_red", ModBlocks.VELVET_BED_RED);
        VELVET_BED_ITEM_BLACK = registerBedItem("colored_velvet_bed_black", ModBlocks.VELVET_BED_BLACK);

        IForgeRegistry<Item> registry = event.getRegistry();
        registry.register(CRYSTAL_SEAL_UNHINGED);
        registry.register(CRYSTAL_SEAL_ALCHEMY);
        registry.register(CRYSTAL_SEAL_SPIRITS);
        registry.register(CRYSTAL_SEAL_ENCHANTER);
        registry.register(CRYSTAL_SEAL_TITAN);
        registry.register(CRYSTAL_SEAL_DOOMSAYER);
        registry.register(BATTLESTAFF);
        registry.register(TRIDENT);
        registry.register(PLUSHIE);
        registry.register(LOOT_SACK);
        registry.register(RANG);
        registry.register(GEM_BOX);
        registry.register(SUPPLY_BOX);
        registry.register(AUGMENT_BOX);
        registry.register(INSCRIPTION_BOX);
        registry.register(OMEGA_BOX);
        registry.register(CATALYST_BOX);
        registry.register(ENIGMA_EGG);
        registry.register(BENITOITE_GEMSTONE);
        registry.register(WUTODIC_GEMSTONE);
        registry.register(ECHOING_GEMSTONE);
        registry.register(POGGING_GEMSTONE);
        registry.register(ENDER_HEART);
        registry.register(ENDER_EYE);
        registry.register(ENDER_ARTIFACT);
        registry.register(ENDER_CRYSTAL);
        registry.register(ALTAR_DECATALYZER);
        //registry.register(VAULT_AMULET);
        registry.register(CHROMATIC_IRON_ANGEL_RING);
        registry.register(CHROMATIC_GOLD_ANGEL_RING);
        registry.register(CHROMATIC_STEEL_ANGEL_RING);
        registry.register(BLACK_CHROMATIC_STEEL_ANGEL_RING);
        registry.register(PRISMATIC_ANGEL_RING);
        registry.register(EXPERTISE_ORB_ITEM);
        registry.register(WOLD_EGG);
        registry.register(VAULT_NECROMANCER_EGG);
        registry.register(BOOGIEMAN_EGG);
        registry.register(ROBOT_EGG);
        registry.register(MONSTER_EYE_EGG);
        registry.register(BLUE_BLAZE_EGG);
        registry.register(FRENZY_CAPSTONE);
        registry.register(PROSPEROUS_CAPSTONE);
        registry.register(ALL_SEEING_EYE_CAPSTONE);
        registry.register(ENCHANTED_CAPSTONE);
        registry.register(MYTHIC_CAPSTONE);
        registry.register(VENDOOR_CAPSTONE);
        registry.register(REPAIR_AUGMENTER);
        registry.register(CRYSTAL_REINFORCEMENT);
        registry.register(RESONATING_REINFORCEMENT);
        registry.register(CHISELING_FOCUS);
        registry.register(RUINED_ESSENCE);
        registry.register(OBELISK_RESONATOR);
        registry.register(NULLITE_FRAGMENT);
        registry.register(NULLITE_CRYSTAL);
        registry.register(ZEPHYR_CHARM);
        registry.register(STYLISH_FOCUS);
        registry.register(VAULT_ROCK_CANDY);
        registry.register(ROTTEN_HEART);
        registry.register(ROTTEN_APPLE);
        registry.register(VERDANT_GLOBULE);
        registry.register(ERRATIC_EMBER);
        registry.register(REFINED_POWDER);
        registry.register(AURIC_CRYSTAL);
        registry.register(INGREDIENT_TEMPLATE);
        registry.register(DECO_POTION);
        registry.register(CATALYST_STABILITY);
        registry.register(CATALYST_AMPLIFYING);
        registry.register(CATALYST_FOCUSING);
        registry.register(CATALYST_TEMPORAL);
        registry.register(CATALYST_UNSTABLE);
        registry.register(UBER_CHAOS_CATALYST);
        registry.register(HASTY_POMEGRANATE);
        registry.register(VAULTAR_BOX);
        registry.register(WISDOM_FRUIT);
        registry.register(CHROMATIC_GOLD_NUGGET);
        registry.register(CHROMATIC_GOLD_INGOT);
        registry.register(SMASHED_VAULT_GEM);
        registry.register(SMASHED_VAULT_GEM_CLUSTER);
        registry.register(WOLD_STAR_CHUNK);
        registry.register(WOLD_STAR);
        registry.register(POG_PRISM);
        registry.register(VAULT_DECO_SCROLL);
        registry.register(ARCANE_ESSENCE);
        registry.register(ARCANE_SHARD);
        registry.register(EXTRAORDINARY_POG_PRISM);
        registry.register(HEART_OF_CHAOS);
        registry.register(GEM_REAGENT_GORGINITE);
        registry.register(GEM_REAGENT_BOMIGNITE);
        registry.register(GEM_REAGENT_ISKALLIUM);
        registry.register(GEM_REAGENT_PETEZANITE);
        registry.register(GEM_REAGENT_TUBIUM);
        registry.register(GEM_REAGENT_ASHIUM);
        registry.register(GEM_REAGENT_XENIUM);
        registry.register(GEM_REAGENT_SPARKLETINE);
        registry.register(GEM_REAGENT_UPALINE);
        registry.register(IDONA_DAGGER);
        registry.register(WENDARR_GEM);
        registry.register(VELARA_APPLE);
        registry.register(TOME_OF_TENOS);
        registry.register(POLTERGEIST_PLUM);
        registry.register(CRYSTAL_SEAL_ZEALOT);
        registry.register(DIAMOND_RING);
        registry.register(ETCHED_VAULT_LAYOUT);
        registry.register(RESEARCH_TOKEN);
        registry.register(SCAVENGER_POUCH_ITEM);
        registry.register(XL_BACKPACK);
        registry.register(DRAGON_FRUIT);
        registry.register(ONE_UP_MUSHROOM);
        registry.register(SUPER_MUSHROOM);
        registry.register(BLAZING_FOCUS);
        registry.register(ECCENTRIC_FOCUS);
        registry.register(EMPOWERED_FUNDAMENTAL_FOCUS);
        registry.register(ORB_FRAME);
        registry.register(SKILL_ESSENCE);
        registry.register(SKILL_SHARD);
        registry.register(POWER_CRYSTAL);
        registry.register(POWER_ORB);
        registry.register(DAMAGE_CORE);
        registry.register(FRACTURE_CORE);
        registry.register(LOOT_STATUE_VAULT);
        registry.register(LOOT_STATUE_GIFT);
        registry.register(LOOT_STATUE_GIFT_MEGA);
        registry.register(LOOT_STATUE_ARENA);
        registry.register(SHIELD);
        registry.register(RAID_PLAQUE_BLOCK_ITEM);
        registry.register(POWER_DUST);
        registry.register(POWER_SHARD);
        registry.register(VELVET_BED_ITEM_WHITE);
        registry.register(VELVET_BED_ITEM_ORANGE);
        registry.register(VELVET_BED_ITEM_MAGENTA);
        registry.register(VELVET_BED_ITEM_LIGHT_BLUE);
        registry.register(VELVET_BED_ITEM_YELLOW);
        registry.register(VELVET_BED_ITEM_LIME);
        registry.register(VELVET_BED_ITEM_PINK);
        registry.register(VELVET_BED_ITEM_GRAY);
        registry.register(VELVET_BED_ITEM_LIGHT_GRAY);
        registry.register(VELVET_BED_ITEM_CYAN);
        registry.register(VELVET_BED_ITEM_PURPLE);
        registry.register(VELVET_BED_ITEM_BLUE);
        registry.register(VELVET_BED_ITEM_BROWN);
        registry.register(VELVET_BED_ITEM_GREEN);
        registry.register(VELVET_BED_ITEM_RED);
        registry.register(VELVET_BED_ITEM_BLACK);

    }

    // Merged from the former init.additions class.
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, WoldsVaults.MOD_ID);

    private static ColoredVelvetBedItem registerBedItem(String name, Block block) {
                return new ColoredVelvetBedItem(name, block, new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS).stacksTo(1));
    }
}
