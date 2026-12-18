package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.core.Direction;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraftforge.client.model.generators.BlockModelBuilder;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackBlock;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.blocks.DecoIdonaAltarBlock;
import xyz.iwolfking.woldsvaults.blocks.DecoMonolithBlock;
import xyz.iwolfking.woldsvaults.blocks.DecoObeliskBlock;
import xyz.iwolfking.woldsvaults.blocks.FracturedObelisk;
import xyz.iwolfking.woldsvaults.init.ModBlocks;

public class ModBlockStateProvider extends BlockStateProvider {
    private final ModelFile EMPTY = models().getExistingFile(modLoc("block/base/nothing"));
    private final ExistingFileHelper efh;

    public ModBlockStateProvider(DataGenerator gen, ExistingFileHelper exFileHelper) {
        super(gen, WoldsVaults.MOD_ID, exFileHelper);
        efh = exFileHelper;
    }

    @Override
    protected void registerStatesAndModels() {
        generateMonolithController();
        generateDecoMonolith();
        generateDecoObelisk();
        generateXLBackpack();
        ModBlocks.CUSTOM_VAULT_CRATES.forEach((s, crateBlock) -> {
            vaultCrate(crateBlock, efh, WoldsVaults.id("block/vault_crate_" + s));
            //generateGenericItemModelBlockState(crateBlock);
        });
        generateGenericItemModelBlockState(ModBlocks.DECO_SCAVENGER_ALTAR_BLOCK);
        generateGenericItemModelBlockState(ModBlocks.DECO_LODESTONE_BLOCK);
        generateGenericItemModelBlockState(ModBlocks.DUNGEON_PEDESTAL_BLOCK);
        generateGenericItemModelBlockState(ModBlocks.BREWING_ALTAR);

        generateTwoTallItemModelBlockState(ModBlocks.FRACTURED_OBELISK);
        simpleBlockWithItem(ModBlocks.HELLISH_SAND_BLOCK);
        simpleBlockWithItem(ModBlocks.ISKALLIAN_LEAVES_BLOCK);
        simpleBlockWithItem(ModBlocks.NULLITE_ORE);
        simpleBlockWithItem(ModBlocks.CHROMATIC_GOLD_BLOCK);
        simpleBlockWithItem(ModBlocks.OMEGA_POG_BLOCK);
        simpleBlockWithItem(ModBlocks.ECHO_POG_BLOCK);
        simpleBlockWithItem(ModBlocks.SURVIVAL_MOB_BARRIER);

        decoGodAltar(ModBlocks.DECO_IDONA_ALTAR_BLOCK, VaultGod.IDONA);
        decoGodAltar(ModBlocks.DECO_TENOS_ALTAR_BLOCK, VaultGod.TENOS);
        decoGodAltar(ModBlocks.DECO_WENDARR_ALTAR_BLOCK, VaultGod.WENDARR);
        decoGodAltar(ModBlocks.DECO_VELARA_ALTAR_BLOCK, VaultGod.VELARA);
    }

    private void simpleBlockWithItem(Block block) {
        simpleBlock(block);
        itemModels().withExistingParent(block.getRegistryName().getPath(), modLoc("block/" + block.getRegistryName().getPath()));
    }

    private void generateGenericItemModelBlockState(Block block) {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(block);
        ModelFile existingModel = models().getExistingFile(modLoc("block/" + block.getRegistryName().getPath()));

        vbb.setModels(vbb.partialState(), vbb.partialState().modelForState().modelFile(existingModel).build());

        itemModels().withExistingParent(block.getRegistryName().getPath(), modLoc("block/" + block.getRegistryName().getPath()));
    }

    private void generateTwoTallItemModelBlockState(Block block) {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(block);
        ModelFile existingModel = models().getExistingFile(modLoc("block/" + block.getRegistryName().getPath()));

        vbb.setModels(vbb.partialState().with(FracturedObelisk.HALF, DoubleBlockHalf.UPPER),
                vbb.partialState().modelForState().modelFile(EMPTY).build());
        vbb.setModels(vbb.partialState().with(FracturedObelisk.HALF, DoubleBlockHalf.LOWER),
                vbb.partialState().modelForState().modelFile(existingModel).build());

        itemModels().withExistingParent(block.getRegistryName().getPath(), modLoc("block/" + block.getRegistryName().getPath()));
    }

    private void generateDecoObelisk() {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(ModBlocks.DECO_OBELISK_BLOCK);
        ModelFile inactive = models().getExistingFile(modLoc("block/obelisk_inactive"));
        ModelFile active = models().getExistingFile(modLoc("block/obelisk_active"));

        vbb.setModels(vbb.partialState().with(DecoObeliskBlock.HALF, DoubleBlockHalf.UPPER),
                vbb.partialState().modelForState().modelFile(EMPTY).build());

        vbb.setModels(vbb.partialState().with(DecoObeliskBlock.HALF, DoubleBlockHalf.LOWER)
                        .with(DecoObeliskBlock.FILLED, false),
                vbb.partialState().modelForState().modelFile(inactive).build());

        vbb.setModels(vbb.partialState().with(DecoObeliskBlock.HALF, DoubleBlockHalf.LOWER)
                        .with(DecoObeliskBlock.FILLED, true),
                vbb.partialState().modelForState().modelFile(active).build());

        itemModels().withExistingParent("obelisk", modLoc("block/obelisk_inactive"));
    }

    private void generateDecoMonolith() {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(ModBlocks.DECO_MONOLITH_BLOCK);
        ModelFile extinguished = models().getExistingFile(modLoc("block/monolith_extinguished"));
        ModelFile lit = models().getExistingFile(modLoc("block/monolith_lit"));
        ModelFile destroyed = models().getExistingFile(modLoc("block/monolith_destroyed"));

        vbb.setModels(vbb.partialState().with(DecoMonolithBlock.STATE, DecoMonolithBlock.State.EXTINGUISHED),
                vbb.partialState().modelForState().modelFile(extinguished).build());

        vbb.setModels(vbb.partialState().with(DecoMonolithBlock.STATE, DecoMonolithBlock.State.LIT),
                vbb.partialState().modelForState().modelFile(lit).build());

        vbb.setModels(vbb.partialState().with(DecoMonolithBlock.STATE, DecoMonolithBlock.State.DESTROYED),
                vbb.partialState().modelForState().modelFile(destroyed).build());


        itemModels().withExistingParent("monolith", modLoc("block/monolith_lit"));
    }

    private void generateMonolithController() {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(ModBlocks.MONOLITH_CONTROLLER);

        BlockModelBuilder b = models().withExistingParent("monolith_controller", modLoc("block/base/nothing"))
                .texture("particle", modLoc("block/monolith_controller"));

        vbb.setModels(vbb.partialState(), vbb.partialState().modelForState().modelFile(b).build());
    }

    private void generateXLBackpack() {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(ModBlocks.XL_BACKPACK);
        ModelFile existingModel = models().getExistingFile(modLoc("block/xl_backpack"));

        vbb.setModels(vbb.partialState().with(BackpackBlock.FACING, Direction.NORTH),
                vbb.partialState().modelForState().modelFile(existingModel).build());

        vbb.setModels(vbb.partialState().with(BackpackBlock.FACING, Direction.EAST),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(90).build());

        vbb.setModels(vbb.partialState().with(BackpackBlock.FACING, Direction.SOUTH),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(180).build());

        vbb.setModels(vbb.partialState().with(BackpackBlock.FACING, Direction.WEST),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(270).build());

        itemModels().withExistingParent("xl_backpack", modLoc("block/xl_backpack"));
    }

    private void simpleBlockWithTextures(Block block, ModelFile parent, String frameKey, ResourceLocation frameTex, String topKey, ResourceLocation topTex, String crateKey, ResourceLocation crateTex) {
        ModelFile model = models().withExistingParent(block.getRegistryName().getPath(), parent.getLocation())
                .texture(frameKey, frameTex)
                .texture(topKey, topTex)
                .texture(crateKey, crateTex)
                .texture("particle", crateTex);

        // Assign the blockstate to use this model
        simpleBlock(block, models().getExistingFile(ResourceLocation.fromNamespaceAndPath(block.getRegistryName().getNamespace(), "block/" + block.getRegistryName().getPath())));
        itemModels().withExistingParent(block.getRegistryName().getPath(), model.getLocation());
    }

    private void vaultCrate(Block block, ExistingFileHelper efh, ResourceLocation crateTexture) {
        simpleBlockWithTextures(block, new ModelFile.ExistingModelFile(WoldsVaults.id("block/vault_crate"), efh), "1", VaultMod.id("block/loot_crate_frame"), "2", VaultMod.id("block/loot_crate_top"), "3", crateTexture);
    }

    private void decoGodAltar(Block variant, VaultGod god) {
        VariantBlockStateBuilder vbb = this.getVariantBuilder(variant);
        ModelFile existingModel = models().getExistingFile(VaultMod.id("block/god_altar/" + god.getName().toLowerCase()));

        vbb.setModels(vbb.partialState().with(DecoIdonaAltarBlock.FACING, Direction.SOUTH),
                vbb.partialState().modelForState().modelFile(existingModel).build());

        vbb.setModels(vbb.partialState().with(DecoIdonaAltarBlock.FACING, Direction.WEST),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(90).build());

        vbb.setModels(vbb.partialState().with(DecoIdonaAltarBlock.FACING, Direction.NORTH),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(180).build());

        vbb.setModels(vbb.partialState().with(DecoIdonaAltarBlock.FACING, Direction.EAST),
                vbb.partialState().modelForState().modelFile(existingModel).rotationY(270).build());

        itemModels().withExistingParent("deco_god_altar_" + god.getName().toLowerCase(), VaultMod.id("block/god_altar/" + god.getName().toLowerCase()));
    }
}
