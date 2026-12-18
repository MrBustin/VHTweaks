package xyz.iwolfking.woldsvaults.init;

import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.blocks.tiles.*;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITIES, WoldsVaults.MOD_ID);

    public static final RegistryObject<BlockEntityType<GlobeExpanderBlockEntity>> GLOBE_EXPANDER_ENTITY = BLOCK_ENTITIES.register("globe_expander_entity",
            () -> BlockEntityType.Builder.of(GlobeExpanderBlockEntity::new, ModBlocks.GLOBE_EXPANDER).build(null));

    public static final RegistryObject<BlockEntityType<EventBlockEntity>> EVENT_BLOCK_ENTITY = BLOCK_ENTITIES.register("event_block_entity",
            () -> BlockEntityType.Builder.of(EventBlockEntity::new, ModBlocks.EVENT_BLOCK).build(null));

    public static final RegistryObject<BlockEntityType<LootStatueBlockEntity>> LOOT_STATUE_BLOCK_ENTITY = BLOCK_ENTITIES.register("loot_statue_block_entity",
            () -> BlockEntityType.Builder.of(LootStatueBlockEntity::new,
                    ModBlocks.LOOT_STATUE_VAULT,
                    ModBlocks.LOOT_STATUE_ARENA,
                    ModBlocks.LOOT_STATUE_GIFT,
                    ModBlocks.LOOT_STATUE_GIFT_MEGA
                    ).build(null));

    public static final RegistryObject<BlockEntityType<RaidPlaqueTileEntity>> RAID_PLAQUE_BLOCK_ENTITY = BLOCK_ENTITIES.register("raid_plaque_block_entity",
            () -> BlockEntityType.Builder.of(RaidPlaqueTileEntity::new, ModBlocks.RAID_PLAQUE).build(null));

    public static final RegistryObject<BlockEntityType<StatueCauldronBlockEntity>> STATUE_CAULDRON_BLOCK_ENTITY = BLOCK_ENTITIES.register("statue_cauldron_block_entity",
            () -> BlockEntityType.Builder.of(StatueCauldronBlockEntity::new, ModBlocks.STATUE_CAULDRON).build(null));

    public static final RegistryObject<BlockEntityType<PlayerTraderBlockEntity>> PLAYER_TRADER_BLOCK_ENTITY = BLOCK_ENTITIES.register("player_trader_block_entity",
            () -> BlockEntityType.Builder.of(PlayerTraderBlockEntity::new, ModBlocks.PLAYER_TRADER).build(null));

    public static final RegistryObject<BlockEntityType<EventConditionBlockEntity>> EVENT_CONDITION_BLOCK_ENTITY = BLOCK_ENTITIES.register("event_condition_block_entity",
            () -> BlockEntityType.Builder.of(EventConditionBlockEntity::new, ModBlocks.EVENT_CONDITION_BLOCK).build(null));

    public static final RegistryObject<BlockEntityType<EventActiveBlockEntity>> EVENT_ACTIVE_BLOCK_ENTITY = BLOCK_ENTITIES.register("event_active_block_entity",
            () -> BlockEntityType.Builder.of(EventActiveBlockEntity::new, ModBlocks.EVENT_ACTIVE_BLOCK).build(null));

    public static final RegistryObject<BlockEntityType<ColoredVelvetBedBlockEntity>> COLORED_VELVET_BED_BLOCK_ENTITY = BLOCK_ENTITIES.register("colored_velvet_bed_block_entity",
            () -> BlockEntityType.Builder.of(ColoredVelvetBedBlockEntity::new,
                    ModBlocks.VELVET_BED_WHITE,
                    ModBlocks.VELVET_BED_ORANGE,
                    ModBlocks.VELVET_BED_MAGENTA,
                    ModBlocks.VELVET_BED_LIGHT_BLUE,
                    ModBlocks.VELVET_BED_YELLOW,
                    ModBlocks.VELVET_BED_LIME,
                    ModBlocks.VELVET_BED_PINK,
                    ModBlocks.VELVET_BED_GRAY,
                    ModBlocks.VELVET_BED_LIGHT_GRAY,
                    ModBlocks.VELVET_BED_CYAN,
                    ModBlocks.VELVET_BED_PURPLE,
                    ModBlocks.VELVET_BED_BLUE,
                    ModBlocks.VELVET_BED_BROWN,
                    ModBlocks.VELVET_BED_GREEN,
                    ModBlocks.VELVET_BED_RED,
                    ModBlocks.VELVET_BED_BLACK
            ).build(null));
}
