package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.block.VaultCrateBlock;
import iskallia.vault.block.VaultCrateBlock.Type;
import net.minecraft.world.level.block.Block;
import xyz.iwolfking.vhapi.api.extensions.general.VaultCrateTypeFactory;
import xyz.iwolfking.woldsvaults.mixin.accessors.BlockEntityTypeAccessor;

import java.util.HashSet;
import java.util.Set;

public class ModVaultCrateTypes {
    private static final Class<?>[] SWITCH_USERS = { VaultCrateBlock.class };

    public static final Type ALCHEMY = VaultCrateTypeFactory.INSTANCE.create("ALCHEMY", ModBlocks.getCrateFor("alchemy"), SWITCH_USERS);
    public static final Type BRUTAL_BOSSES = VaultCrateTypeFactory.INSTANCE.create("BRUTAL_BOSSES", ModBlocks.getCrateFor("brutal_bosses"), SWITCH_USERS);
    public static final Type ENCHANTED_ELIXIR = VaultCrateTypeFactory.INSTANCE.create("ENCHANTED_ELIXIR", ModBlocks.getCrateFor("enchanted_elixir"), SWITCH_USERS);
    public static final Type UNHINGED_SCAVENGER = VaultCrateTypeFactory.INSTANCE.create("UNHINGED_SCAVENGER", ModBlocks.getCrateFor("unhinged_scavenger"), SWITCH_USERS);
    public static final Type HAUNTED_BRAZIERS = VaultCrateTypeFactory.INSTANCE.create("HAUNTED_BRAZIERS", ModBlocks.getCrateFor("haunted_braziers"), SWITCH_USERS);
    public static final Type BALLISTIC_BINGO = VaultCrateTypeFactory.INSTANCE.create("BALLISTIC_BINGO", ModBlocks.getCrateFor("ballistic_bingo"), SWITCH_USERS);
    public static final Type ZEALOT = VaultCrateTypeFactory.INSTANCE.create("ZEALOT", ModBlocks.getCrateFor("zealot"), SWITCH_USERS);

    public static void init() {
        // Extend the existing type after block registration, preserving all vanilla and addon crates.
        BlockEntityTypeAccessor type = (BlockEntityTypeAccessor) iskallia.vault.init.ModBlocks.VAULT_CRATE_TILE_ENTITY;
        Set<Block> validBlocks = new HashSet<>(type.woldsvaults$getValidBlocks());
        validBlocks.addAll(ModBlocks.CUSTOM_VAULT_CRATES.values());
        type.woldsvaults$setValidBlocks(validBlocks);
    }
}
