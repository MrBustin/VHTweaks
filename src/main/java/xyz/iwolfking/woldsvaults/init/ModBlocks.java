package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.VaultMod;
import iskallia.vault.block.*;
import iskallia.vault.block.entity.CardboardBoxTileEntity;
import iskallia.vault.block.render.ChallengeControllerRenderer;
import iskallia.vault.block.render.ScavengerAltarRenderer;
import iskallia.vault.item.CoinBlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.event.RegistryEvent;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackBlock;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackBlockEntity;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.blocks.*;
import xyz.iwolfking.woldsvaults.blocks.LootStatueBlock;
// VH 4.3 disabled: import xyz.iwolfking.woldsvaults.blocks.challenge.ProtectVillagerControllerProxyBlock;
import xyz.iwolfking.woldsvaults.blocks.challenge.TempleControllerProxyBlock;
import xyz.iwolfking.woldsvaults.blocks.challenge.TempleControllerBlock;
import xyz.iwolfking.woldsvaults.blocks.renderers.challenge.TempleControllerRenderer;
// VH 4.3 disabled: import xyz.iwolfking.woldsvaults.blocks.renderers.challenge.ProtectVillagerControllerProxyRenderer;
import xyz.iwolfking.woldsvaults.blocks.renderers.challenge.TempleControllerProxyRenderer;
// VH 4.3 disabled: import xyz.iwolfking.woldsvaults.blocks.tiles.challenge.ProtectVillagerControllerProxyBlockEntity;
import xyz.iwolfking.woldsvaults.blocks.tiles.challenge.TempleControllerProxyBlockEntity;
// VH 4.3 disabled: import xyz.iwolfking.woldsvaults.blocks.tiles.challenge.ProtectVillagerControllerTileEntity;
import xyz.iwolfking.woldsvaults.blocks.tiles.challenge.TempleControllerTileEntity;
import xyz.iwolfking.woldsvaults.client.renderers.BrewingAltarRenderer;
import xyz.iwolfking.woldsvaults.blocks.renderers.DecoGridGatewayRenderer;
import xyz.iwolfking.woldsvaults.blocks.renderers.DungeonPedestalRenderer;
import xyz.iwolfking.woldsvaults.blocks.renderers.SurvivalMobBarrierRenderer;
import xyz.iwolfking.woldsvaults.blocks.tiles.*;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;

import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;

public class ModBlocks {

    public static final Block CHROMATIC_GOLD_BLOCK;
    public static final Block OMEGA_POG_BLOCK;
    public static final Block ECHO_POG_BLOCK;
    public static final Block GEM_POG_BLOCK;
    public static final Block COMPRESSED_VAULT_DIAMOND_BLOCK;
    public static final Block COMPRESSED_VAULT_ESSENCE;
    public static final Block COMPRESSED_VAULT_ESSENCE_2;
    public static final Block COMPRESSED_VAULT_CARBON;
    public static final Block KNOWLEDGE_STAR_BLOCK;
    public static final FracturedObelisk FRACTURED_OBELISK;
    public static final MonolithControllerBlock MONOLITH_CONTROLLER;
    public static final Block NULLITE_ORE;


    public static final HellishSandBlock WENDARR_SAND;
    public static final HellishSandBlock TENOS_SAND;
    public static final HellishSandBlock VELARA_SAND;
    public static final HellishSandBlock IDONA_SAND;

    public static final CardboardBoxBlock RED_CARDBOARD_BOX;
    public static final CardboardBoxBlock YELLOW_CARDBOARD_BOX;
    public static final CardboardBoxBlock GREEN_CARDBOARD_BOX;
    public static final CardboardBoxBlock BLUE_CARDBOARD_BOX;


    public static final VaultSalvagerBlock VAULT_SALVAGER_BLOCK;
    public static final IskallianLeavesBlock ISKALLIAN_LEAVES_BLOCK;
    public static final HellishSandBlock HELLISH_SAND_BLOCK;
    public static final DungeonPedestalBlock DUNGEON_PEDESTAL_BLOCK;
    public static final DecoScavengerAltarBlock DECO_SCAVENGER_ALTAR_BLOCK;
    public static final DecoBossRunePillarBlock DECO_BOSS_RUNE_PILLAR_BLOCK;
    public static final DecoObeliskBlock DECO_OBELISK_BLOCK;
    public static final DecoLodestoneBlock DECO_LODESTONE_BLOCK;
    public static final DecoMonolithBlock DECO_MONOLITH_BLOCK;
    public static final SurvivalMobBarrier SURVIVAL_MOB_BARRIER;
    public static final DecoGridGatewayBlock DECO_GRID_GATEWAY_BLOCK;
    public static final CoinPileDecorBlock VAULT_PALLADIUM_PILE;
    public static final CoinPileDecorBlock VAULT_IRIDIUM_PILE;
    public static final BrewingAltar BREWING_ALTAR;

    public static final BreakableCrateBlock CRYSTALLIZED_STONE;
    public static BlockItem VAULT_PALLADIUM;
    public static BlockItem VAULT_IRIDIUM;

    public static final DecoIdonaAltarBlock DECO_IDONA_ALTAR_BLOCK;
    public static final DecoTenosAltarBlock DECO_TENOS_ALTAR_BLOCK;
    public static final DecoWendarrAltarBlock DECO_WENDARR_ALTAR_BLOCK;
    public static final DecoVelaraAltarBlock DECO_VELARA_ALTAR_BLOCK;

// VH 4.3 disabled:     public static final ProtectVillagerControllerProxyBlock PROTECT_VILLAGER_CONTROLLER_PROXY;
    public static final TempleControllerProxyBlock TEMPLE_CONTROLLER_PROXY;
// VH 4.3 disabled:     public static final ChallengeControllerBlock PROTECT_VILLAGER_CONTROLLER;
    public static final TempleControllerBlock TEMPLE_CONTROLLER;

    public static final GlobeExpanderBlock GLOBE_EXPANDER;
    public static final EventBlock EVENT_BLOCK;
    public static final LootStatueBlock LOOT_STATUE_VAULT;
    public static final LootStatueBlock LOOT_STATUE_GIFT;
    public static final LootStatueBlock LOOT_STATUE_GIFT_MEGA;
    public static final LootStatueBlock LOOT_STATUE_ARENA;
    public static final StatueCauldronBlock STATUE_CAULDRON;
    public static final PlayerTraderBlock PLAYER_TRADER;
    public static final CrystalTraderControllerBlock CRYSTAL_TRADER_CONTROLLER;
    public static final EventConditionBlock EVENT_CONDITION_BLOCK;
    public static final EventActiveBlock EVENT_ACTIVE_BLOCK;
    public static final Block POWER_BLOCK;
    public static final Block CUT_CALCITE_BRICKS;
    public static final StairBlock POLISHED_CUT_CALCITE_STAIRS;
    public static final StairBlock RED_NETHER_BRICK_STAIRS;
    public static final StairBlock SMOOTH_SANDSTONE_STAIRS;
    public static final StairBlock BLUE_NETHER_BRICK_STAIRS;
    public static final StairBlock VAULT_STONE_BRICK_STAIRS;
    public static final RotatedPillarBlock POLISHED_CALCITE_PILLAR;
    public static final PillarBlock GILDED_PILLAR;
    public static final Block GILDED_BRICKS;
    public static final Block SMOOTH_CRACKED_GILDED_BRICKS;
    public static final Block SMOOTH_GILDED_BRICKS;
    public static final Block IDONA_BRICKS;
    public static final Block IDONA_DARK_SMOOTH_BRICKS;
    public static final Block IDONA_GEMMED_BLOCK;
    public static final PillarBlock VELVET_ORNATE_PILLAR;
    public static final Block ORNATE_BRICKS;
    public static final Block CRACKED_ORNATE_BRICKS;
    public static final Block VELVET_ORNATE_BRICKS;
    public static final Block TENOS_BOOKSHELF;
    public static final Block TENOS_BRICKS;
    public static final Block TENOS_DARK_SMOOTH_BRICKS;
    public static final Block TENOS_GEMMED_BLOCK;
    public static final RotatedPillarBlock TENOS_LOG;
    public static final PillarBlock VAULT_STONE_PILLAR;
    public static final Block VELARA_BRICKS;
    public static final Block VELARA_DARK_SMOOTH_BRICKS;
    public static final Block VELARA_GEMMED_BLOCK;
    public static final RotatedPillarBlock VELARA_BLOOMING_LOG;
    public static final StairBlock VELARA_STAIRS;
    public static final Block WENDARR_BRICKS;
    public static final Block WENDARR_DARK_SMOOTH_BRICKS;
    public static final Block WENDARR_GEMMED_BLOCK;
    public static final Block WENDARR_JEWELED_BLOCK;
    public static final FacingCarpetBlock VECTOR_BLOCK;
    public static final RotateableFoolsGold FOOLS_GOLD;
    public static final EnchantedFireBlock ENCHANTED_FIRE;
    public static final Block RAID_PLAQUE;
    public static final ColoredVelvetBed VELVET_BED_WHITE;
    public static final ColoredVelvetBed VELVET_BED_ORANGE;
    public static final ColoredVelvetBed VELVET_BED_MAGENTA;
    public static final ColoredVelvetBed VELVET_BED_LIGHT_BLUE;
    public static final ColoredVelvetBed VELVET_BED_YELLOW;
    public static final ColoredVelvetBed VELVET_BED_LIME;
    public static final ColoredVelvetBed VELVET_BED_PINK;
    public static final ColoredVelvetBed VELVET_BED_GRAY;
    public static final ColoredVelvetBed VELVET_BED_LIGHT_GRAY;
    public static final ColoredVelvetBed VELVET_BED_CYAN;
    public static final ColoredVelvetBed VELVET_BED_PURPLE;
    public static final ColoredVelvetBed VELVET_BED_BLUE;
    public static final ColoredVelvetBed VELVET_BED_BROWN;
    public static final ColoredVelvetBed VELVET_BED_GREEN;
    public static final ColoredVelvetBed VELVET_BED_RED;
    public static final ColoredVelvetBed VELVET_BED_BLACK;

    public static final BlockEntityType<VaultSalvagerTileEntity> VAULT_SALVAGER_ENTITY;
    public static final BlockEntityType<IskallianLeavesTileEntity> ISKALLIAN_LEAVES_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<HellishSandTileEntity> HELLISH_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<WendarrSandTileEntity> WENDARR_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<TenosSandTileEntity> TENOS_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<VelaraSandTileEntity> VELARA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<IdonaSandTileEntity> IDONA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DungeonPedestalTileEntity> DUNGEON_PEDESTAL_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoScavengerAltarEntity> DECO_SCAVENGER_ALTAR_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoBossRunePillarEntity> DECO_BOSS_RUNE_PILLAR_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoObeliskTileEntity> DECO_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoLodestoneTileEntity> DECO_LODESTONE_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoMonolithTileEntity> DECO_MONOLITH_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<SurvivalMobBarrierTileEntity> SURVIVAL_MOB_BARRIER_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoGridGatewayTileEntity> DECO_GRID_GATEWAY_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoIdonaAltarTileEntity> DECO_IDONA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoTenosAltarTileEntity> DECO_TENOS_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoWendarrAltarTileEntity> DECO_WENDARR_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<DecoVelaraAltarTileEntity> DECO_VELARA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<BrewingAltarTileEntity> BREWING_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<FracturedObeliskTileEntity> FRACTURED_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<MonolithControllerTileEntity> MONOLITH_CONTROLLER_BLOCK_ENTITY_TYPE;
    public static final BlockEntityType<BackpackBlockEntity> SOPHISTICATED_BACKPACK;
    public static final BlockEntityType<CardboardBoxTileEntity> RED_CARDBOARD_BOX_TILE_ENTITY;
    public static final BlockEntityType<CardboardBoxTileEntity> YELLOW_CARDBOARD_BOX_TILE_ENTITY;
    public static final BlockEntityType<CardboardBoxTileEntity> GREEN_CARDBOARD_BOX_TILE_ENTITY;
    public static final BlockEntityType<CardboardBoxTileEntity> BLUE_CARDBOARD_BOX_TILE_ENTITY;

    public static final BackpackBlock XL_BACKPACK;
    public static final Map<String, VaultCrateBlock> CUSTOM_VAULT_CRATES = new LinkedHashMap<>();

    static {
        VAULT_PALLADIUM_PILE = new CoinPileDecorBlock();
        VAULT_IRIDIUM_PILE = new CoinPileDecorBlock();
        BREWING_ALTAR = new BrewingAltar();
        ModCustomVaultObjectiveEntries.getEntries().forEach(entry ->
                CUSTOM_VAULT_CRATES.put(entry.getId(), new VaultCrateBlock()));
        // Keep the existing block available while the Brutal Bosses objective is disabled.
        CUSTOM_VAULT_CRATES.put("brutal_bosses", new VaultCrateBlock());
        CRYSTALLIZED_STONE = new BreakableCrateBlock();
        VAULT_PALLADIUM  = new CoinBlockItem(VAULT_PALLADIUM_PILE, new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS));
        VAULT_IRIDIUM  = new CoinBlockItem(VAULT_IRIDIUM_PILE, new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS));
        VAULT_SALVAGER_BLOCK = new VaultSalvagerBlock();
        ISKALLIAN_LEAVES_BLOCK = new IskallianLeavesBlock();
        HELLISH_SAND_BLOCK = new HellishSandBlock();
        WENDARR_SAND = new HellishSandBlock(ModBlocks::getWendarrSandTileEntityType);
        TENOS_SAND = new HellishSandBlock(ModBlocks::getTenosSandTileEntityType);
        VELARA_SAND = new HellishSandBlock(ModBlocks::getVelaraSandTileEntityType);
        IDONA_SAND = new HellishSandBlock(ModBlocks::getIdonaSandTileEntityType);
        DUNGEON_PEDESTAL_BLOCK = new DungeonPedestalBlock();
        DECO_SCAVENGER_ALTAR_BLOCK = new DecoScavengerAltarBlock();
        DECO_BOSS_RUNE_PILLAR_BLOCK = new DecoBossRunePillarBlock();
        DECO_OBELISK_BLOCK = new DecoObeliskBlock();
        DECO_LODESTONE_BLOCK = new DecoLodestoneBlock();
        DECO_MONOLITH_BLOCK = new DecoMonolithBlock();
        SURVIVAL_MOB_BARRIER = new SurvivalMobBarrier();
        DECO_GRID_GATEWAY_BLOCK = new DecoGridGatewayBlock();
        DECO_IDONA_ALTAR_BLOCK = new DecoIdonaAltarBlock();
        DECO_TENOS_ALTAR_BLOCK = new DecoTenosAltarBlock();
        DECO_WENDARR_ALTAR_BLOCK = new DecoWendarrAltarBlock();
        DECO_VELARA_ALTAR_BLOCK = new DecoVelaraAltarBlock();
        XL_BACKPACK = new BackpackBlock(12000);
        CHROMATIC_GOLD_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.GOLD_BLOCK).strength(3.0F, 6.0F));
        OMEGA_POG_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).strength(9.0F, 60000.0F));
        ECHO_POG_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).strength(6.0F, 40000.0F));
        GEM_POG_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.NETHERITE_BLOCK).strength(3.0F, 1000.0F));
        FRACTURED_OBELISK = new FracturedObelisk();
        MONOLITH_CONTROLLER = new MonolithControllerBlock();
        NULLITE_ORE = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(250F, 1500F));
        COMPRESSED_VAULT_CARBON = new Block(BlockBehaviour.Properties.copy(Blocks.GOLD_BLOCK).strength(3.0F, 6.0F));
        COMPRESSED_VAULT_DIAMOND_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.DIAMOND_BLOCK).strength(5.0F, 500.0F));
        COMPRESSED_VAULT_ESSENCE = new Block(BlockBehaviour.Properties.copy(Blocks.SAND).strength(8.0F, 200.0F));
        COMPRESSED_VAULT_ESSENCE_2 = new Block(BlockBehaviour.Properties.copy(Blocks.SAND).strength(10.0F, 200.0F));
        KNOWLEDGE_STAR_BLOCK = new Block(BlockBehaviour.Properties.copy(Blocks.GOLD_BLOCK).strength(3.0F, 6.0F));
        VAULT_SALVAGER_ENTITY = BlockEntityType.Builder.of(VaultSalvagerTileEntity::new, new Block[]{VAULT_SALVAGER_BLOCK}).build(null);

        GLOBE_EXPANDER = new GlobeExpanderBlock(BlockBehaviour.Properties.of(Material.METAL).strength(-1, 3.6E8F).noOcclusion());
        EVENT_BLOCK = new EventBlock(BlockBehaviour.Properties.of(Material.BARRIER).strength(-1, 3.6E8F).noOcclusion().noCollission().noDrops());
        LOOT_STATUE_VAULT = new LootStatueBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        LOOT_STATUE_GIFT = new LootStatueBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        LOOT_STATUE_GIFT_MEGA = new LootStatueBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        LOOT_STATUE_ARENA = new LootStatueBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        STATUE_CAULDRON = new StatueCauldronBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        PLAYER_TRADER = new PlayerTraderBlock(BlockBehaviour.Properties.of(Material.STONE).strength(3.0F, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        CRYSTAL_TRADER_CONTROLLER = new CrystalTraderControllerBlock(BlockBehaviour.Properties.of(Material.STONE).strength(-1, 3.6E8F).noOcclusion().noDrops());
        EVENT_CONDITION_BLOCK = new EventConditionBlock(BlockBehaviour.Properties.of(Material.STONE).strength(-1, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        EVENT_ACTIVE_BLOCK = new EventActiveBlock(BlockBehaviour.Properties.of(Material.STONE).strength(-1, 3.6E8F).noOcclusion().requiresCorrectToolForDrops());
        POWER_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(1.5F, 1200.0F).noOcclusion().requiresCorrectToolForDrops());
        CUT_CALCITE_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).sound(SoundType.CALCITE).strength(2000000, 3.6E8F).noOcclusion());
        POLISHED_CUT_CALCITE_STAIRS = new StairBlock(Blocks.CALCITE::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).sound(SoundType.CALCITE).strength(2000000, 3.6E8F).noOcclusion());
        RED_NETHER_BRICK_STAIRS = new StairBlock(Blocks.RED_NETHER_BRICKS::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        SMOOTH_SANDSTONE_STAIRS = new StairBlock(Blocks.SMOOTH_SANDSTONE::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        BLUE_NETHER_BRICK_STAIRS = new StairBlock(Blocks.NETHER_BRICKS::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).sound(SoundType.NETHER_BRICKS).strength(2000000, 3.6E8F).noOcclusion());
        VAULT_STONE_BRICK_STAIRS = new StairBlock(iskallia.vault.init.ModBlocks.VAULT_STONE_BRICKS::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        POLISHED_CALCITE_PILLAR = new RotatedPillarBlock(BlockBehaviour.Properties.of(Material.STONE).sound(SoundType.CALCITE).strength(2000000, 3.6E8F).noOcclusion());
        GILDED_PILLAR = new PillarBlock(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        GILDED_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        SMOOTH_CRACKED_GILDED_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        SMOOTH_GILDED_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        IDONA_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        IDONA_DARK_SMOOTH_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        IDONA_GEMMED_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELVET_ORNATE_PILLAR = new PillarBlock(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        ORNATE_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        CRACKED_ORNATE_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELVET_ORNATE_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        TENOS_BOOKSHELF = new Block(BlockBehaviour.Properties.of(Material.WOOD).strength(2000000, 3.6E8F).noOcclusion());
        TENOS_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        TENOS_DARK_SMOOTH_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        TENOS_GEMMED_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        TENOS_LOG = new RotatedPillarBlock(BlockBehaviour.Properties.of(Material.WOOD).strength(2000000, 3.6E8F).noOcclusion());
        VAULT_STONE_PILLAR = new PillarBlock(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELARA_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELARA_DARK_SMOOTH_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELARA_GEMMED_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VELARA_BLOOMING_LOG = new RotatedPillarBlock(BlockBehaviour.Properties.of(Material.WOOD).strength(2000000, 3.6E8F).noOcclusion());
        VELARA_STAIRS = new StairBlock(Blocks.STONE::defaultBlockState, BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        WENDARR_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        WENDARR_DARK_SMOOTH_BRICKS = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        WENDARR_GEMMED_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        WENDARR_JEWELED_BLOCK = new Block(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        VECTOR_BLOCK = new FacingCarpetBlock(BlockBehaviour.Properties.of(Material.STONE).strength(2000000, 3.6E8F).noOcclusion());
        FOOLS_GOLD = new RotateableFoolsGold(BlockBehaviour.Properties.of(Material.STONE).sound(SoundType.STONE).strength(2.0F, 3600000.0F).noOcclusion());
        ENCHANTED_FIRE = new EnchantedFireBlock(BlockBehaviour.Properties.of(Material.FIRE, MaterialColor.COLOR_PURPLE).noCollission().instabreak().lightLevel(state -> 7).sound(SoundType.WOOL).noDrops());
        RAID_PLAQUE = new RaidPlaqueBlock();
        VELVET_BED_WHITE = bed(DyeColor.WHITE);
        VELVET_BED_ORANGE = bed(DyeColor.ORANGE);
        VELVET_BED_MAGENTA = bed(DyeColor.MAGENTA);
        VELVET_BED_LIGHT_BLUE = bed(DyeColor.LIGHT_BLUE);
        VELVET_BED_YELLOW = bed(DyeColor.YELLOW);
        VELVET_BED_LIME = bed(DyeColor.LIME);
        VELVET_BED_PINK = bed(DyeColor.PINK);
        VELVET_BED_GRAY = bed(DyeColor.GRAY);
        VELVET_BED_LIGHT_GRAY = bed(DyeColor.LIGHT_GRAY);
        VELVET_BED_CYAN = bed(DyeColor.CYAN);
        VELVET_BED_PURPLE = bed(DyeColor.PURPLE);
        VELVET_BED_BLUE = bed(DyeColor.BLUE);
        VELVET_BED_BROWN = bed(DyeColor.BROWN);
        VELVET_BED_GREEN = bed(DyeColor.GREEN);
        VELVET_BED_RED = bed(DyeColor.RED);
        VELVET_BED_BLACK = bed(DyeColor.BLACK);

        ISKALLIAN_LEAVES_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(IskallianLeavesTileEntity::new, new Block[]{ISKALLIAN_LEAVES_BLOCK}).build(null);
        HELLISH_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(HellishSandTileEntity::new, new Block[]{HELLISH_SAND_BLOCK}).build(null);
        WENDARR_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(WendarrSandTileEntity::new, new Block[]{WENDARR_SAND}).build(null);
        TENOS_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(TenosSandTileEntity::new, new Block[]{TENOS_SAND}).build(null);
        VELARA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(VelaraSandTileEntity::new, new Block[]{VELARA_SAND}).build(null);
        IDONA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(IdonaSandTileEntity::new, new Block[]{IDONA_SAND}).build(null);
        DUNGEON_PEDESTAL_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DungeonPedestalTileEntity::new, new Block[]{DUNGEON_PEDESTAL_BLOCK}).build(null);
        DECO_SCAVENGER_ALTAR_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoScavengerAltarEntity::new, new Block[]{DECO_SCAVENGER_ALTAR_BLOCK}).build(null);
        DECO_BOSS_RUNE_PILLAR_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoBossRunePillarEntity::new, new Block[]{DECO_BOSS_RUNE_PILLAR_BLOCK}).build(null);
        DECO_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoObeliskTileEntity::new, new Block[]{DECO_OBELISK_BLOCK}).build(null);
        DECO_LODESTONE_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoLodestoneTileEntity::new, new Block[]{DECO_LODESTONE_BLOCK}).build(null);
        DECO_MONOLITH_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoMonolithTileEntity::new, new Block[]{DECO_MONOLITH_BLOCK}).build(null);
        SURVIVAL_MOB_BARRIER_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(SurvivalMobBarrierTileEntity::new, new Block[]{SURVIVAL_MOB_BARRIER}).build(null);
        DECO_GRID_GATEWAY_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoGridGatewayTileEntity::new, new Block[]{DECO_GRID_GATEWAY_BLOCK}).build(null);
        DECO_IDONA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoIdonaAltarTileEntity::new, new Block[]{DECO_IDONA_ALTAR_BLOCK}).build(null);
        DECO_TENOS_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoTenosAltarTileEntity::new, new Block[]{DECO_TENOS_ALTAR_BLOCK}).build(null);
        DECO_WENDARR_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoWendarrAltarTileEntity::new, new Block[]{DECO_WENDARR_ALTAR_BLOCK}).build(null);
        DECO_VELARA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(DecoVelaraAltarTileEntity::new, new Block[]{DECO_VELARA_ALTAR_BLOCK}).build(null);
        BREWING_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(BrewingAltarTileEntity::new, new Block[]{BREWING_ALTAR}).build(null);
        FRACTURED_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(FracturedObeliskTileEntity::new, new Block[]{FRACTURED_OBELISK}).build(null);
        MONOLITH_CONTROLLER_BLOCK_ENTITY_TYPE = BlockEntityType.Builder.of(MonolithControllerTileEntity::new, new Block[]{MONOLITH_CONTROLLER}).build(null);
        SOPHISTICATED_BACKPACK = BlockEntityType.Builder.of(BackpackBlockEntity::new, new Block[]{XL_BACKPACK}).build(null);

// VH 4.3 disabled:         PROTECT_VILLAGER_CONTROLLER_PROXY = new ProtectVillagerControllerProxyBlock();
        TEMPLE_CONTROLLER_PROXY = new TempleControllerProxyBlock();
// VH 4.3 disabled:         PROTECT_VILLAGER_CONTROLLER = new ChallengeControllerBlock(() -> ModBlocks.PROTECT_VILLAGER_CONTROLLER_TILE_ENTITY);
        TEMPLE_CONTROLLER = new TempleControllerBlock(() -> ModBlocks.TEMPLE_CONTROLLER_TILE_ENTITY);

        RED_CARDBOARD_BOX = new ColoredCardboardBoxBlock(() -> ModBlocks.RED_CARDBOARD_BOX_TILE_ENTITY);
        YELLOW_CARDBOARD_BOX = new ColoredCardboardBoxBlock(() -> ModBlocks.YELLOW_CARDBOARD_BOX_TILE_ENTITY);
        GREEN_CARDBOARD_BOX = new ColoredCardboardBoxBlock(() -> ModBlocks.GREEN_CARDBOARD_BOX_TILE_ENTITY);
        BLUE_CARDBOARD_BOX = new ColoredCardboardBoxBlock(() -> ModBlocks.BLUE_CARDBOARD_BOX_TILE_ENTITY);

        RED_CARDBOARD_BOX_TILE_ENTITY = BlockEntityType.Builder.<CardboardBoxTileEntity>of(ColoredCardboardBoxTileEntity::new, RED_CARDBOARD_BOX).build(null);
        YELLOW_CARDBOARD_BOX_TILE_ENTITY = BlockEntityType.Builder.<CardboardBoxTileEntity>of(ColoredCardboardBoxTileEntity::new, YELLOW_CARDBOARD_BOX).build(null);
        GREEN_CARDBOARD_BOX_TILE_ENTITY = BlockEntityType.Builder.<CardboardBoxTileEntity>of(ColoredCardboardBoxTileEntity::new, GREEN_CARDBOARD_BOX).build(null);
        BLUE_CARDBOARD_BOX_TILE_ENTITY = BlockEntityType.Builder.<CardboardBoxTileEntity>of(ColoredCardboardBoxTileEntity::new, BLUE_CARDBOARD_BOX).build(null);
    }

    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        registerBlock(event, VAULT_SALVAGER_BLOCK, WoldsVaults.id("vault_salvager"));
        registerBlock(event, ISKALLIAN_LEAVES_BLOCK, WoldsVaults.id("iskallian_leaves"));
        registerBlock(event, HELLISH_SAND_BLOCK, WoldsVaults.id("hellish_sand"));
        registerBlock(event, DUNGEON_PEDESTAL_BLOCK, WoldsVaults.id("dungeon_pedestal"));
        registerBlock(event, DECO_SCAVENGER_ALTAR_BLOCK, WoldsVaults.id("scavenger_altar"));
        registerBlock(event, DECO_BOSS_RUNE_PILLAR_BLOCK, WoldsVaults.id("rune_pillar"));
        registerBlock(event, DECO_OBELISK_BLOCK, WoldsVaults.id("obelisk"));
        registerBlock(event, DECO_LODESTONE_BLOCK, WoldsVaults.id("lodestone"));
        registerBlock(event, DECO_MONOLITH_BLOCK, WoldsVaults.id("monolith"));
        registerBlock(event, SURVIVAL_MOB_BARRIER, WoldsVaults.id("mob_barrier_red"));
        registerBlock(event, DECO_GRID_GATEWAY_BLOCK, WoldsVaults.id("grid_gateway"));
        registerBlock(event, DECO_IDONA_ALTAR_BLOCK, WoldsVaults.id("idona_altar"));
        registerBlock(event, DECO_TENOS_ALTAR_BLOCK, WoldsVaults.id("tenos_altar"));
        registerBlock(event, DECO_WENDARR_ALTAR_BLOCK, WoldsVaults.id("wendarr_altar"));
        registerBlock(event, DECO_VELARA_ALTAR_BLOCK, WoldsVaults.id("velara_altar"));
        registerBlock(event, VAULT_PALLADIUM_PILE, WoldsVaults.id("vault_palladium"));
        registerBlock(event, VAULT_IRIDIUM_PILE, WoldsVaults.id("vault_iridium"));
        registerBlock(event, BREWING_ALTAR, WoldsVaults.id("brewing_altar"));
        registerBlock(event, FRACTURED_OBELISK, WoldsVaults.id("fractured_obelisk"));
        registerBlock(event, MONOLITH_CONTROLLER, WoldsVaults.id("monolith_controller"));
        CUSTOM_VAULT_CRATES.forEach((objective, crate) ->
                registerBlock(event, crate, WoldsVaults.id("vault_crate_" + objective)));
        registerBlock(event, CRYSTALLIZED_STONE, WoldsVaults.id("crystallized_stone"));
        registerBlock(event, CHROMATIC_GOLD_BLOCK, WoldsVaults.id("chromatic_gold_block"));
        registerBlock(event, OMEGA_POG_BLOCK, WoldsVaults.id("omega_pog_block"));
        registerBlock(event, ECHO_POG_BLOCK, WoldsVaults.id("echo_pog_block"));
        registerBlock(event, GEM_POG_BLOCK, WoldsVaults.id("gem_pog_block"));
        registerBlock(event, COMPRESSED_VAULT_DIAMOND_BLOCK, WoldsVaults.id("compressed_vault_diamond_block"));
        registerBlock(event, COMPRESSED_VAULT_ESSENCE, WoldsVaults.id("compressed_vault_essence"));
        registerBlock(event, COMPRESSED_VAULT_ESSENCE_2, WoldsVaults.id("compressed_vault_essence_2"));
        registerBlock(event, COMPRESSED_VAULT_CARBON, WoldsVaults.id("compressed_vault_carbon"));
        registerBlock(event, KNOWLEDGE_STAR_BLOCK, WoldsVaults.id("knowledge_star_block"));
        registerBlock(event, WENDARR_SAND, WoldsVaults.id("wendarr_sand"));
        registerBlock(event, TENOS_SAND, WoldsVaults.id("tenos_sand"));
        registerBlock(event, VELARA_SAND, WoldsVaults.id("velara_sand"));
        registerBlock(event, IDONA_SAND, WoldsVaults.id("idona_sand"));
        registerBlock(event, XL_BACKPACK, WoldsVaults.id("xl_backpack"));
        registerBlock(event, RED_CARDBOARD_BOX, WoldsVaults.id("red_cardboard_box"));
        registerBlock(event, YELLOW_CARDBOARD_BOX, WoldsVaults.id("yellow_cardboard_box"));
        registerBlock(event, GREEN_CARDBOARD_BOX, WoldsVaults.id("green_cardboard_box"));
        registerBlock(event, BLUE_CARDBOARD_BOX, WoldsVaults.id("blue_cardboard_box"));
// VH 4.3 disabled:         registerBlock(event, PROTECT_VILLAGER_CONTROLLER_PROXY, WoldsVaults.id("protect_villager_controller_proxy_block"));
        registerBlock(event, TEMPLE_CONTROLLER_PROXY, WoldsVaults.id("temple_controller_proxy"));
// VH 4.3 disabled:         registerBlock(event, PROTECT_VILLAGER_CONTROLLER, WoldsVaults.id("protect_villager_controller"));
        registerBlock(event, TEMPLE_CONTROLLER, WoldsVaults.id("temple_controller"));
        registerBlock(event, NULLITE_ORE, WoldsVaults.id("nullite_ore"));
        registerBlock(event, GLOBE_EXPANDER, WoldsVaults.id("globe_expander"));
        registerBlock(event, EVENT_BLOCK, WoldsVaults.id("event_block"));
        registerBlock(event, LOOT_STATUE_VAULT, WoldsVaults.id("loot_statue_vault"));
        registerBlock(event, LOOT_STATUE_GIFT, WoldsVaults.id("loot_statue_gift"));
        registerBlock(event, LOOT_STATUE_GIFT_MEGA, WoldsVaults.id("loot_statue_gift_mega"));
        registerBlock(event, LOOT_STATUE_ARENA, WoldsVaults.id("loot_statue_arena"));
        registerBlock(event, STATUE_CAULDRON, WoldsVaults.id("statue_cauldron"));
        registerBlock(event, PLAYER_TRADER, WoldsVaults.id("player_trader"));
        registerBlock(event, CRYSTAL_TRADER_CONTROLLER, WoldsVaults.id("crystal_trader_controller"));
        registerBlock(event, EVENT_CONDITION_BLOCK, WoldsVaults.id("event_condition_block"));
        registerBlock(event, EVENT_ACTIVE_BLOCK, WoldsVaults.id("event_active_block"));
        registerBlock(event, POWER_BLOCK, WoldsVaults.id("power_block"));
        registerBlock(event, CUT_CALCITE_BRICKS, WoldsVaults.id("cut_calcite_bricks_mimic"));
        registerBlock(event, POLISHED_CUT_CALCITE_STAIRS, WoldsVaults.id("polished_cut_calcite_stairs_mimic"));
        registerBlock(event, RED_NETHER_BRICK_STAIRS, WoldsVaults.id("red_nether_brick_stairs_mimic"));
        registerBlock(event, SMOOTH_SANDSTONE_STAIRS, WoldsVaults.id("smooth_sandstone_stairs_mimic"));
        registerBlock(event, BLUE_NETHER_BRICK_STAIRS, WoldsVaults.id("blue_nether_brick_stairs_mimic"));
        registerBlock(event, VAULT_STONE_BRICK_STAIRS, WoldsVaults.id("vault_stone_brick_stairs_mimic"));
        registerBlock(event, POLISHED_CALCITE_PILLAR, WoldsVaults.id("polished_calcite_pillar_mimic"));
        registerBlock(event, GILDED_PILLAR, WoldsVaults.id("gilded_pillar_mimic"));
        registerBlock(event, GILDED_BRICKS, WoldsVaults.id("gilded_bricks_mimic"));
        registerBlock(event, SMOOTH_CRACKED_GILDED_BRICKS, WoldsVaults.id("smooth_cracked_gilded_bricks_mimic"));
        registerBlock(event, SMOOTH_GILDED_BRICKS, WoldsVaults.id("smooth_gilded_bricks_mimic"));
        registerBlock(event, IDONA_BRICKS, WoldsVaults.id("idona_bricks_mimic"));
        registerBlock(event, IDONA_DARK_SMOOTH_BRICKS, WoldsVaults.id("idona_dark_smooth_bricks_mimic"));
        registerBlock(event, IDONA_GEMMED_BLOCK, WoldsVaults.id("idona_gemmed_block_mimic"));
        registerBlock(event, VELVET_ORNATE_PILLAR, WoldsVaults.id("velvet_ornate_pillar_mimic"));
        registerBlock(event, ORNATE_BRICKS, WoldsVaults.id("ornate_bricks_mimic"));
        registerBlock(event, CRACKED_ORNATE_BRICKS, WoldsVaults.id("cracked_ornate_bricks_mimic"));
        registerBlock(event, VELVET_ORNATE_BRICKS, WoldsVaults.id("velvet_ornate_bricks_mimic"));
        registerBlock(event, TENOS_BOOKSHELF, WoldsVaults.id("tenos_bookshelf_mimic"));
        registerBlock(event, TENOS_BRICKS, WoldsVaults.id("tenos_bricks_mimic"));
        registerBlock(event, TENOS_DARK_SMOOTH_BRICKS, WoldsVaults.id("tenos_dark_smooth_bricks_mimic"));
        registerBlock(event, TENOS_GEMMED_BLOCK, WoldsVaults.id("tenos_gemmed_block_mimic"));
        registerBlock(event, TENOS_LOG, WoldsVaults.id("tenos_log_mimic"));
        registerBlock(event, VAULT_STONE_PILLAR, WoldsVaults.id("vault_stone_pillar_mimic"));
        registerBlock(event, VELARA_BRICKS, WoldsVaults.id("velara_bricks_mimic"));
        registerBlock(event, VELARA_DARK_SMOOTH_BRICKS, WoldsVaults.id("velara_dark_smooth_bricks_mimic"));
        registerBlock(event, VELARA_GEMMED_BLOCK, WoldsVaults.id("velara_gemmed_block_mimic"));
        registerBlock(event, VELARA_BLOOMING_LOG, WoldsVaults.id("velara_blooming_log_mimic"));
        registerBlock(event, VELARA_STAIRS, WoldsVaults.id("velara_stairs_mimic"));
        registerBlock(event, WENDARR_BRICKS, WoldsVaults.id("wendarr_bricks_mimic"));
        registerBlock(event, WENDARR_DARK_SMOOTH_BRICKS, WoldsVaults.id("wendarr_dark_smooth_bricks_mimic"));
        registerBlock(event, WENDARR_GEMMED_BLOCK, WoldsVaults.id("wendarr_gemmed_block_mimic"));
        registerBlock(event, WENDARR_JEWELED_BLOCK, WoldsVaults.id("wendarr_jeweled_block_mimic"));
        registerBlock(event, VECTOR_BLOCK, WoldsVaults.id("vector_plate_mimic"));
        registerBlock(event, FOOLS_GOLD, WoldsVaults.id("fools_gold"));
        registerBlock(event, ENCHANTED_FIRE, WoldsVaults.id("enchanted_fire"));
        registerBlock(event, RAID_PLAQUE, WoldsVaults.id("raid_plaque"));
        registerBlock(event, VELVET_BED_WHITE, WoldsVaults.id("colored_velvet_bed_white"));
        registerBlock(event, VELVET_BED_ORANGE, WoldsVaults.id("colored_velvet_bed_orange"));
        registerBlock(event, VELVET_BED_MAGENTA, WoldsVaults.id("colored_velvet_bed_magenta"));
        registerBlock(event, VELVET_BED_LIGHT_BLUE, WoldsVaults.id("colored_velvet_bed_light_blue"));
        registerBlock(event, VELVET_BED_YELLOW, WoldsVaults.id("colored_velvet_bed_yellow"));
        registerBlock(event, VELVET_BED_LIME, WoldsVaults.id("colored_velvet_bed_lime"));
        registerBlock(event, VELVET_BED_PINK, WoldsVaults.id("colored_velvet_bed_pink"));
        registerBlock(event, VELVET_BED_GRAY, WoldsVaults.id("colored_velvet_bed_gray"));
        registerBlock(event, VELVET_BED_LIGHT_GRAY, WoldsVaults.id("colored_velvet_bed_light_gray"));
        registerBlock(event, VELVET_BED_CYAN, WoldsVaults.id("colored_velvet_bed_cyan"));
        registerBlock(event, VELVET_BED_PURPLE, WoldsVaults.id("colored_velvet_bed_purple"));
        registerBlock(event, VELVET_BED_BLUE, WoldsVaults.id("colored_velvet_bed_blue"));
        registerBlock(event, VELVET_BED_BROWN, WoldsVaults.id("colored_velvet_bed_brown"));
        registerBlock(event, VELVET_BED_GREEN, WoldsVaults.id("colored_velvet_bed_green"));
        registerBlock(event, VELVET_BED_RED, WoldsVaults.id("colored_velvet_bed_red"));
        registerBlock(event, VELVET_BED_BLACK, WoldsVaults.id("colored_velvet_bed_black"));
    }

    public static void registerTileEntities(RegistryEvent.Register<BlockEntityType<?>> event) {
        registerTileEntity(event, VAULT_SALVAGER_ENTITY, VaultMod.id("vault_salvager_tile_entity"));
        registerTileEntity(event, ISKALLIAN_LEAVES_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("iskallian_leaves_tile_entity"));
        registerTileEntity(event, HELLISH_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("hellish_sand_tile_entity"));
        registerTileEntity(event, WENDARR_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("wendarr_sand_tile_entity"));
        registerTileEntity(event, TENOS_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("tenos_sand_tile_entity"));
        registerTileEntity(event, VELARA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("velara_sand_tile_entity"));
        registerTileEntity(event, IDONA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("idona_sand_tile_entity"));
        registerTileEntity(event, DUNGEON_PEDESTAL_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("dungeon_pedestal_tile_entity"));
        registerTileEntity(event, DECO_SCAVENGER_ALTAR_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("scavenger_altar_deco_tile_entity"));
        registerTileEntity(event, DECO_BOSS_RUNE_PILLAR_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("boss_rune_pillar_deco_tile_entity"));
        registerTileEntity(event, DECO_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("obelisk_deco_tile_entity"));
        registerTileEntity(event, DECO_LODESTONE_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("lodestone_deco_tile_entity"));
        registerTileEntity(event, DECO_MONOLITH_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("monolith_deco_tile_entity"));
        registerTileEntity(event, SURVIVAL_MOB_BARRIER_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("mob_barrier_entity"));
        registerTileEntity(event, DECO_GRID_GATEWAY_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("grid_gateway_deco_tile_entity"));
        registerTileEntity(event, DECO_IDONA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("god_altar.idona_deco_tile_entity"));
        registerTileEntity(event, DECO_TENOS_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("god_altar.tenos_deco_tile_entity"));
        registerTileEntity(event, DECO_WENDARR_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("god_altar.wendarr_deco_tile_entity"));
        registerTileEntity(event, DECO_VELARA_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("god_altar.velara_deco_tile_entity"));
        registerTileEntity(event, BREWING_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("brewing_altar_tile_entity"));
        registerTileEntity(event, FRACTURED_OBELISK_TILE_ENTITY_BLOCK_ENTITY_TYPE, WoldsVaults.id("fractured_obelisk_tile_entity"));
        registerTileEntity(event, MONOLITH_CONTROLLER_BLOCK_ENTITY_TYPE, WoldsVaults.id("monolith_controller_tile_entity"));
        registerTileEntity(event, RED_CARDBOARD_BOX_TILE_ENTITY, WoldsVaults.id("red_cardboard_box_tile_entity"));
        registerTileEntity(event, YELLOW_CARDBOARD_BOX_TILE_ENTITY, WoldsVaults.id("yellow_cardboard_box_tile_entity"));
        registerTileEntity(event, GREEN_CARDBOARD_BOX_TILE_ENTITY, WoldsVaults.id("green_cardboard_box_tile_entity"));
        registerTileEntity(event, BLUE_CARDBOARD_BOX_TILE_ENTITY, WoldsVaults.id("blue_cardboard_box_tile_entity"));
// VH 4.3 disabled:         registerTileEntity(event, PROTECT_VILLAGER_CONTROLLER_TILE_ENTITY, WoldsVaults.id("protect_villager_controller_tile_entity"));
        registerTileEntity(event, TEMPLE_CONTROLLER_TILE_ENTITY, WoldsVaults.id("temple_controller_tile_entity"));
// VH 4.3 disabled:         registerTileEntity(event, PROTECT_VILLAGER_CONTROLLER_PROXY_TILE_ENTITY, WoldsVaults.id("protect_villager_controller_proxy_tile_entity"));
        registerTileEntity(event, TEMPLE_CONTROLLER_PROXY_TILE_ENTITY, WoldsVaults.id("temple_controller_proxy_tile_entity"));
    }

    public static void registerBlockItems(RegistryEvent.Register<Item> event) {
        registerBlockItem(event, VAULT_SALVAGER_BLOCK);
        registerBlockItem(event, ISKALLIAN_LEAVES_BLOCK);
        registerBlockItem(event, HELLISH_SAND_BLOCK);
        registerBlockItem(event, DUNGEON_PEDESTAL_BLOCK);
        registerBlockItem(event, DECO_SCAVENGER_ALTAR_BLOCK);
        registerBlockItem(event, DECO_BOSS_RUNE_PILLAR_BLOCK);
        registerBlockItem(event, DECO_OBELISK_BLOCK);
        registerBlockItem(event, DECO_LODESTONE_BLOCK);
        registerBlockItem(event, DECO_MONOLITH_BLOCK);
        registerBlockItem(event, SURVIVAL_MOB_BARRIER);
        registerBlockItem(event, DECO_GRID_GATEWAY_BLOCK);
        registerBlockItem(event, DECO_IDONA_ALTAR_BLOCK);
        registerBlockItem(event, DECO_TENOS_ALTAR_BLOCK);
        registerBlockItem(event, DECO_WENDARR_ALTAR_BLOCK);
        registerBlockItem(event, DECO_VELARA_ALTAR_BLOCK);
// VH 4.3 disabled:         registerBlockItem(event, PROTECT_VILLAGER_CONTROLLER_PROXY, 1);
        registerBlockItem(event, TEMPLE_CONTROLLER_PROXY, 1);
// VH 4.3 disabled:         registerBlockItem(event, PROTECT_VILLAGER_CONTROLLER, 1);
        registerBlockItem(event, TEMPLE_CONTROLLER, 1);
        registerBlockItem(event, CHROMATIC_GOLD_BLOCK);
        registerBlockItem(event, OMEGA_POG_BLOCK);
        registerBlockItem(event, ECHO_POG_BLOCK);
        registerBlockItem(event, GEM_POG_BLOCK);
        registerBlockItem(event, COMPRESSED_VAULT_DIAMOND_BLOCK);
        registerBlockItem(event, COMPRESSED_VAULT_ESSENCE);
        registerBlockItem(event, COMPRESSED_VAULT_ESSENCE_2);
        registerBlockItem(event, COMPRESSED_VAULT_CARBON);
        registerBlockItem(event, KNOWLEDGE_STAR_BLOCK);
        registerBlockItem(event, WENDARR_SAND);
        registerBlockItem(event, TENOS_SAND);
        registerBlockItem(event, VELARA_SAND);
        registerBlockItem(event, IDONA_SAND);
        registerBlockItem(event, VAULT_PALLADIUM_PILE, VAULT_PALLADIUM);
        registerBlockItem(event, VAULT_IRIDIUM_PILE, VAULT_IRIDIUM);
        registerBlockItem(event, BREWING_ALTAR);
        CUSTOM_VAULT_CRATES.values().forEach(crate ->
                registerBlockItem(event, crate, 1, Item.Properties::fireResistant));
        registerBlockItem(event, CRYSTALLIZED_STONE);
        registerBlockItem(event, RED_CARDBOARD_BOX);
        registerBlockItem(event, YELLOW_CARDBOARD_BOX);
        registerBlockItem(event, GREEN_CARDBOARD_BOX);
        registerBlockItem(event, BLUE_CARDBOARD_BOX);
        registerBlockItem(event, NULLITE_ORE);
        registerBlockItem(event, GLOBE_EXPANDER);
        registerBlockItem(event, EVENT_BLOCK);
        registerBlockItem(event, STATUE_CAULDRON);
        registerBlockItem(event, PLAYER_TRADER);
        registerBlockItem(event, CRYSTAL_TRADER_CONTROLLER);
        registerBlockItem(event, EVENT_CONDITION_BLOCK);
        registerBlockItem(event, EVENT_ACTIVE_BLOCK);
        registerBlockItem(event, POWER_BLOCK);
        registerBlockItem(event, CUT_CALCITE_BRICKS);
        registerBlockItem(event, POLISHED_CUT_CALCITE_STAIRS);
        registerBlockItem(event, RED_NETHER_BRICK_STAIRS);
        registerBlockItem(event, SMOOTH_SANDSTONE_STAIRS);
        registerBlockItem(event, BLUE_NETHER_BRICK_STAIRS);
        registerBlockItem(event, VAULT_STONE_BRICK_STAIRS);
        registerBlockItem(event, POLISHED_CALCITE_PILLAR);
        registerBlockItem(event, GILDED_PILLAR);
        registerBlockItem(event, GILDED_BRICKS);
        registerBlockItem(event, SMOOTH_CRACKED_GILDED_BRICKS);
        registerBlockItem(event, SMOOTH_GILDED_BRICKS);
        registerBlockItem(event, IDONA_BRICKS);
        registerBlockItem(event, IDONA_DARK_SMOOTH_BRICKS);
        registerBlockItem(event, IDONA_GEMMED_BLOCK);
        registerBlockItem(event, VELVET_ORNATE_PILLAR);
        registerBlockItem(event, ORNATE_BRICKS);
        registerBlockItem(event, CRACKED_ORNATE_BRICKS);
        registerBlockItem(event, VELVET_ORNATE_BRICKS);
        registerBlockItem(event, TENOS_BOOKSHELF);
        registerBlockItem(event, TENOS_BRICKS);
        registerBlockItem(event, TENOS_DARK_SMOOTH_BRICKS);
        registerBlockItem(event, TENOS_GEMMED_BLOCK);
        registerBlockItem(event, TENOS_LOG);
        registerBlockItem(event, VAULT_STONE_PILLAR);
        registerBlockItem(event, VELARA_BRICKS);
        registerBlockItem(event, VELARA_DARK_SMOOTH_BRICKS);
        registerBlockItem(event, VELARA_GEMMED_BLOCK);
        registerBlockItem(event, VELARA_BLOOMING_LOG);
        registerBlockItem(event, VELARA_STAIRS);
        registerBlockItem(event, WENDARR_BRICKS);
        registerBlockItem(event, WENDARR_DARK_SMOOTH_BRICKS);
        registerBlockItem(event, WENDARR_GEMMED_BLOCK);
        registerBlockItem(event, WENDARR_JEWELED_BLOCK);
        registerBlockItem(event, VECTOR_BLOCK);
        registerBlockItem(event, FOOLS_GOLD);
        registerBlockItem(event, ENCHANTED_FIRE);
    }

    public static void registerTileEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(DECO_SCAVENGER_ALTAR_ENTITY_BLOCK_ENTITY_TYPE, ScavengerAltarRenderer::new);
        event.registerBlockEntityRenderer(SURVIVAL_MOB_BARRIER_TILE_ENTITY_BLOCK_ENTITY_TYPE, SurvivalMobBarrierRenderer::new);
        event.registerBlockEntityRenderer(DUNGEON_PEDESTAL_TILE_ENTITY_BLOCK_ENTITY_TYPE, DungeonPedestalRenderer::new);
        event.registerBlockEntityRenderer(DECO_GRID_GATEWAY_TILE_ENTITY_BLOCK_ENTITY_TYPE, DecoGridGatewayRenderer::new);
        event.registerBlockEntityRenderer(BREWING_ALTAR_TILE_ENTITY_BLOCK_ENTITY_TYPE, BrewingAltarRenderer::new);
// VH 4.3 disabled:         event.registerBlockEntityRenderer(PROTECT_VILLAGER_CONTROLLER_TILE_ENTITY, ChallengeControllerRenderer::new);
        event.registerBlockEntityRenderer(TEMPLE_CONTROLLER_TILE_ENTITY, TempleControllerRenderer::new);
// VH 4.3 disabled:         event.registerBlockEntityRenderer(PROTECT_VILLAGER_CONTROLLER_PROXY_TILE_ENTITY, ProtectVillagerControllerProxyRenderer::new);
        event.registerBlockEntityRenderer(TEMPLE_CONTROLLER_PROXY_TILE_ENTITY, TempleControllerProxyRenderer::new);
    }

    private static void registerBlock(RegistryEvent.Register<Block> event, Block block, ResourceLocation id) {
        block.setRegistryName(id);
        event.getRegistry().register(block);
    }

    private static BlockEntityType<WendarrSandTileEntity> getWendarrSandTileEntityType() {
        return WENDARR_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    }

    private static BlockEntityType<TenosSandTileEntity> getTenosSandTileEntityType() {
        return TENOS_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    }

    private static BlockEntityType<VelaraSandTileEntity> getVelaraSandTileEntityType() {
        return VELARA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    }

    private static BlockEntityType<IdonaSandTileEntity> getIdonaSandTileEntityType() {
        return IDONA_SAND_TILE_ENTITY_BLOCK_ENTITY_TYPE;
    }

// VH 4.3 disabled:     public static final BlockEntityType<ProtectVillagerControllerTileEntity> PROTECT_VILLAGER_CONTROLLER_TILE_ENTITY =
// VH 4.3 disabled:             BlockEntityType.Builder.of(ProtectVillagerControllerTileEntity::new, PROTECT_VILLAGER_CONTROLLER).build(null);

// VH 4.3 disabled:     public static final BlockEntityType<ProtectVillagerControllerProxyBlockEntity> PROTECT_VILLAGER_CONTROLLER_PROXY_TILE_ENTITY =
// VH 4.3 disabled:             BlockEntityType.Builder.of(ProtectVillagerControllerProxyBlockEntity::new, PROTECT_VILLAGER_CONTROLLER_PROXY).build(null);


    public static final BlockEntityType<TempleControllerTileEntity> TEMPLE_CONTROLLER_TILE_ENTITY =
            BlockEntityType.Builder.of(TempleControllerTileEntity::new, TEMPLE_CONTROLLER).build(null);

    public static final BlockEntityType<TempleControllerProxyBlockEntity> TEMPLE_CONTROLLER_PROXY_TILE_ENTITY =
            BlockEntityType.Builder.of(TempleControllerProxyBlockEntity::new, TEMPLE_CONTROLLER_PROXY).build(null);

    private static <T extends BlockEntity> void registerTileEntity(RegistryEvent.Register<BlockEntityType<?>> event, BlockEntityType<?> type, ResourceLocation id) {
        type.setRegistryName(id);
        event.getRegistry().register(type);
    }

    private static void registerBlockItem(RegistryEvent.Register<Item> event, Block block) {
        registerBlockItem(event, block, 64);
    }

    private static void registerBlockItem(RegistryEvent.Register<Item> event, Block block, int maxStackSize) {
        registerBlockItem(event, block, maxStackSize, (properties) -> {
        });
    }

    private static void registerBlockItem(RegistryEvent.Register<Item> event, Block block, int maxStackSize, Consumer<Item.Properties> adjustProperties) {
        Item.Properties properties = (new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS).stacksTo(maxStackSize);
        adjustProperties.accept(properties);
        registerBlockItem(event, block, new BlockItem(block, properties));
    }

    private static void registerBlockItem(RegistryEvent.Register<Item> event, Block block, BlockItem blockItem) {
        blockItem.setRegistryName(block.getRegistryName());
        event.getRegistry().register(blockItem);
    }

    public static VaultCrateBlock getCrateFor(String objective) {
        VaultCrateBlock crate = CUSTOM_VAULT_CRATES.get(objective.toLowerCase(Locale.ROOT));
        return crate != null ? crate : iskallia.vault.init.ModBlocks.VAULT_CRATE;
    }

    private static ColoredVelvetBed bed(DyeColor pColor) {
        return new ColoredVelvetBed(pColor, BlockBehaviour.Properties.of(Material.WOOL,
                (pBlockState) -> pBlockState.getValue(BedBlock.PART) == BedPart.FOOT ? pColor.getMaterialColor() : MaterialColor.WOOL).sound(SoundType.WOOD).strength(0.2F).noOcclusion());
    }
}
