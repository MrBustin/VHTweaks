package xyz.iwolfking.woldsvaults.datagen;

import iskallia.vault.VaultMod;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import xyz.iwolfking.vhapi.api.registry.CustomCatalystModelRegistry;
import xyz.iwolfking.vhapi.api.registry.CustomInscriptionModelRegistry;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.items.ToolModifierNullifyingItem;

import java.util.List;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(DataGenerator gen, ExistingFileHelper efh) {
        super(gen, WoldsVaults.MOD_ID, efh);
    }

    @Override
    protected void registerModels() {
        simpleItem(ModItems.ARCANE_ESSENCE);
        simpleItem(ModItems.ARCANE_SHARD);
        simpleItem(ModItems.ARCANE_ESSENCE);
        simpleItem(ModItems.BLACK_CHROMATIC_STEEL_ANGEL_RING);
        simpleItem(ModItems.BLAZING_FOCUS);
        simpleItem(ModItems.CATALYST_BOX);
        simpleItem(ModItems.CHISELING_FOCUS);
        simpleItem(ModItems.CHROMATIC_GOLD_ANGEL_RING);
        simpleItem(ModItems.CHROMATIC_IRON_ANGEL_RING);
        simpleItem(ModItems.CHROMATIC_STEEL_ANGEL_RING);
        simpleItem(ModItems.CRYSTAL_REINFORCEMENT);
        simpleItem(ModItems.CRYSTAL_SEAL_ZEALOT);
        simpleItem(ModItems.CRYSTAL_SEAL_ENCHANTER);
        simpleItem(ModItems.CRYSTAL_SEAL_DOOMSAYER);
        simpleItem(ModItems.CRYSTAL_SEAL_SPIRITS);
        simpleItem(ModItems.CRYSTAL_SEAL_TITAN);
        simpleItem(ModItems.CRYSTAL_SEAL_ALCHEMY);
        simpleItem(ModItems.CRYSTAL_SEAL_UNHINGED);
        simpleItem(ModItems.ECCENTRIC_FOCUS);
        simpleItem(ModItems.ENIGMA_EGG);
        simpleItem(ModItems.EXPERTISE_ORB_ITEM);
        simpleItem(ModItems.EXTRAORDINARY_POG_PRISM);
        simpleItem(ModItems.VAULT_DECO_SCROLL);
        simpleItem(ModItems.HASTY_POMEGRANATE);
        simpleItem(ModItems.HEART_OF_CHAOS);
        simpleItem(ModItems.IDONA_DAGGER);
        simpleItem(ModItems.INSCRIPTION_BOX);
        simpleItem(ModItems.NULLITE_CRYSTAL);
        simpleItem(ModItems.NULLITE_FRAGMENT);
        simpleItem(ModItems.OBELISK_RESONATOR);
        simpleItem(ModItems.OMEGA_BOX);
        simpleItem(ModItems.SUPPLY_BOX);
        simpleItem(ModItems.AUGMENT_BOX);
        simpleItem(ModItems.ALTAR_DECATALYZER);
        simpleItem(ModItems.CHROMATIC_GOLD_INGOT);
        simpleItem(ModItems.CHROMATIC_GOLD_NUGGET);
        simpleItem(ModItems.SMASHED_VAULT_GEM);
        simpleItem(ModItems.SMASHED_VAULT_GEM_CLUSTER);
        simpleItem(ModItems.POG_PRISM);
        simpleItem(ModItems.POLTERGEIST_PLUM);
        simpleItem(ModItems.PRISMATIC_ANGEL_RING);
        simpleItem(ModItems.REPAIR_AUGMENTER);
        simpleItem(ModItems.SCAVENGER_POUCH_ITEM);
        getBuilder(ModItems.RESEARCH_TOKEN.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile(
                        ResourceLocation.parse("builtin/entity")
                ));
        singleTexture("research_token_base", ResourceLocation.withDefaultNamespace("item/generated"), WoldsVaults.id("item/research_token"));
        simpleItem(ModItems.RESEARCH_TOKEN);
        simpleItem(ModItems.RESONATING_REINFORCEMENT);
        simpleItem(ModItems.RUINED_ESSENCE);
        simpleItem(ModItems.TOME_OF_TENOS);
        simpleItem(ModItems.VAULT_ROCK_CANDY);
        simpleItem(ModItems.VAULTAR_BOX);
        simpleItem(ModItems.GEM_BOX);
        simpleItem(ModItems.WOLD_STAR);
        simpleItem(ModItems.WOLD_STAR_CHUNK);
        simpleItem(ModItems.GEM_REAGENT_ASHIUM);
        simpleItem(ModItems.GEM_REAGENT_BOMIGNITE);
        simpleItem(ModItems.GEM_REAGENT_GORGINITE);
        simpleItem(ModItems.GEM_REAGENT_ISKALLIUM);
        simpleItem(ModItems.GEM_REAGENT_PETEZANITE);
        simpleItem(ModItems.GEM_REAGENT_SPARKLETINE);
        simpleItem(ModItems.GEM_REAGENT_UPALINE);
        simpleItem(ModItems.GEM_REAGENT_TUBIUM);
        simpleItem(ModItems.GEM_REAGENT_XENIUM);
        simpleItem(ModItems.VELARA_APPLE);
        simpleItem(ModItems.WENDARR_GEM);
        simpleItem(ModItems.WISDOM_FRUIT);
        simpleItem(ModItems.ZEPHYR_CHARM);
        simpleItem(ModItems.AURIC_CRYSTAL);
        simpleItem(ModItems.ERRATIC_EMBER);
        simpleItem(ModItems.INGREDIENT_TEMPLATE);
        simpleItem(ModItems.REFINED_POWDER);
        simpleItem(ModItems.ROTTEN_APPLE);
        simpleItem(ModItems.ROTTEN_HEART);
        simpleItem(ModItems.VERDANT_GLOBULE);
        simpleItem(ModItems.CATALYST_STABILITY);
        simpleItem(ModItems.CATALYST_AMPLIFYING);
        simpleItem(ModItems.CATALYST_FOCUSING);
        simpleItem(ModItems.CATALYST_TEMPORAL);
        simpleItem(ModItems.CATALYST_UNSTABLE);
        simpleItem(ModItems.CRYSTAL_SEAL_ALCHEMY);
        simpleItem(ModItems.SKILL_ESSENCE);
        simpleItem(ModItems.SKILL_SHARD);

        withExistingParent("owned_crafting_table",
                mcLoc("item/crafting_table"));

        spawnEgg(ModItems.BLUE_BLAZE_EGG);
        spawnEgg(ModItems.BOOGIEMAN_EGG);
        spawnEgg(ModItems.MONSTER_EYE_EGG);
        spawnEgg(ModItems.ROBOT_EGG);
        spawnEgg(ModItems.WOLD_EGG);
        spawnEgg(ModItems.VAULT_NECROMANCER_EGG);

        simpleResource("alchemy_bottle");
        simpleLayeredResource("bubbling_contents00", "alchemy_bottle", "bubbling_contents00"); // 1 ingredient
        simpleLayeredResource("bubbling_contents01", "alchemy_bottle", "bubbling_contents01"); // 2 ingredients
        simpleLayeredResource("bubbling_contents02", "alchemy_bottle", "bubbling_contents02"); // 3 ingredients
        simpleLayeredResource("bubbling_contents03", "alchemy_bottle", "bubbling_contents03"); // cooking
        generatePotionItem();

        // are we fr
        itemWithTexture(ModItems.UBER_CHAOS_CATALYST, "vault_catalyst_unhinged");
        itemWithTexture(ModItems.STYLISH_FOCUS, "stylish_orb");
        itemWithTexture(ModItems.VENDOOR_CAPSTONE, "vendoor_capstone");
        itemWithTexture(ModItems.PROSPEROUS_CAPSTONE, "prosperous_capstone");
        itemWithTexture(ModItems.FRENZY_CAPSTONE, "frenzy_capstone");
        itemWithTexture(ModItems.ENCHANTED_CAPSTONE, "enchanted_capstone");
        itemWithTexture(ModItems.ALL_SEEING_EYE_CAPSTONE, "all_seeing_eye_capstone");

        CustomInscriptionModelRegistry.getModelMap().forEach(this::allInscription);
        CustomCatalystModelRegistry.getModelMap().forEach(this::vaultCatalyst);

        generateChiselingFocusItem();
    }

    private ItemModelBuilder simpleItem(Item item) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + item.getRegistryName().getPath()));
    }


    private void allInscription(int modelNumber, String modelNameOverride) {
        vaultInscription(modelNumber, modelNameOverride);
        vaultSuperInscription(modelNumber, modelNameOverride);
    }

    private ItemModelBuilder vaultInscription(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/inscription/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/inscription/" + modelNameOverride));
    }

    private ItemModelBuilder vaultSuperInscription(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/inscription/super/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/inscription/" + modelNameOverride));
    }

    private ItemModelBuilder vaultCatalyst(int modelNumber, String modelNameOverride) {
        return getBuilder(VaultMod.id("item/catalyst/" + modelNumber).toString())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0",
                        VaultMod.id("item/catalyst/" + modelNameOverride));
    }

    private ItemModelBuilder simpleResource(String resource) {
        return withExistingParent(resource,
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + resource));
    }

    private ItemModelBuilder simpleLayeredResource(String modelName, String base, String overlay) {
        return withExistingParent(modelName, ResourceLocation.parse("item/generated"))
                .texture("layer0", WoldsVaults.id("item/" + base))
                .texture("layer1", WoldsVaults.id("item/" + overlay));
    }

    private void spawnEgg(Item item) {
        withExistingParent(item.getRegistryName().getPath(), ResourceLocation.parse("item/template_spawn_egg"));
    }

    private ItemModelBuilder itemWithTexture(Item item, String texture) {
        return withExistingParent(item.getRegistryName().getPath(),
                ResourceLocation.parse("item/generated")).texture("layer0",
                WoldsVaults.id("item/" + texture));
    }

    private void generatePotionItem() {
        getBuilder(ModItems.DECO_POTION.getRegistryName().getPath())
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/alchemy_bottle"))
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.1f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents00")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.2f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents01")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.3f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents02")))
                .end()
                .override()
                .predicate(WoldsVaults.id("potion_variant"), 0.4f)
                .model(new ModelFile.UncheckedModelFile(modLoc("item/bubbling_contents03")))
                .end();
    }

    private void generateChiselingFocusItem() {
        String baseName = ModItems.CHISELING_FOCUS.getRegistryName().getPath();
        ItemModelBuilder builder = getBuilder(baseName)
                .parent(new ModelFile.UncheckedModelFile("item/generated"))
                .texture("layer0", modLoc("item/" + baseName));

        List<String> types = ToolModifierNullifyingItem.CHISELING_MODIFIER_TYPES;
        for (int i = 0; i < types.size(); i++) {
            String modifierType = types.get(i);
            float value = (float) Math.round((i + 1) * 1.0) / 100.0F;
            String relativePath = baseName + "/" + baseName + "_" + modifierType;
            String itemModelPath = "item/" + relativePath;

            withExistingParent(itemModelPath, ResourceLocation.parse("item/generated"))
                    .texture("layer0", WoldsVaults.id("item/" + relativePath));

            builder.override()
                    .predicate(WoldsVaults.id("chiseling_modifier"), value)
                    .model(new ModelFile.UncheckedModelFile(modLoc(itemModelPath)))
                    .end();
        }
    }
}
