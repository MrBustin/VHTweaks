package xyz.iwolfking.woldsvaults.jei;

import dev.attackeight.just_enough_vh.jei.LabeledLootInfo;
import iskallia.vault.client.gui.screen.player.AbstractSkillTabElementContainerScreen;
import iskallia.vault.integration.jei.lootinfo.LootInfo;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.registration.IGuiHandlerRegistration;
import mezz.jei.api.registration.IRecipeCatalystRegistration;
import mezz.jei.api.registration.IRecipeCategoryRegistration;
import mezz.jei.api.registration.IRecipeRegistration;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.TextComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.configs.Configs;
import xyz.iwolfking.woldsvaults.configs.vault.AbstractStatueLootConfig;
import xyz.iwolfking.woldsvaults.init.ModBlocks;
import xyz.iwolfking.woldsvaults.init.ModConfigs;
import xyz.iwolfking.woldsvaults.init.ModItems;

import java.util.ArrayList;
import java.util.List;

import static dev.attackeight.just_enough_vh.jei.JEIRecipeProvider.getFromPool;
import static dev.attackeight.just_enough_vh.jei.TheVaultJEIPlugin.*;

@JeiPlugin
@SuppressWarnings("unused")
public class WoldsVaultsJeiPlugin implements IModPlugin {

    public static final RecipeType<LootInfo> ENIGMA_EGG = RecipeType.create(WoldsVaults.MOD_ID, "enigma_egg", LootInfo.class);
    public static final RecipeType<LootInfo> OMEGA_BOX = RecipeType.create(WoldsVaults.MOD_ID, "omega_box", LootInfo.class);
    public static final RecipeType<LootInfo> GEM_BOX = RecipeType.create(WoldsVaults.MOD_ID, "gem_box", LootInfo.class);
    public static final RecipeType<LootInfo> SUPPLY_BOX = RecipeType.create(WoldsVaults.MOD_ID, "supply_box", LootInfo.class);
    public static final RecipeType<LootInfo> AUGMENT_BOX = RecipeType.create(WoldsVaults.MOD_ID, "augment_box", LootInfo.class);
    public static final RecipeType<LootInfo> INSCRIPTION_BOX = RecipeType.create(WoldsVaults.MOD_ID, "inscription_box", LootInfo.class);
    public static final RecipeType<LootInfo> CATALYST_BOX = RecipeType.create(WoldsVaults.MOD_ID, "catalyst_box", LootInfo.class);
    public static final RecipeType<LootInfo> VAULTAR_BOX = RecipeType.create(WoldsVaults.MOD_ID, "vaultar_box", LootInfo.class);

    public static final RecipeType<LabeledLootInfo> VA_ARENA_STATUE = RecipeType.create(WoldsVaults.MOD_ID, "va_arena_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_GIFT_STATUE = RecipeType.create(WoldsVaults.MOD_ID, "va_gift_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_MEGA_GIFT_STATUE = RecipeType.create(WoldsVaults.MOD_ID, "va_mega_gift_statue", LabeledLootInfo.class);
    public static final RecipeType<LabeledLootInfo> VA_VAULT_STATUE = RecipeType.create(WoldsVaults.MOD_ID, "va_vault_statue", LabeledLootInfo.class);


    @Override
    public @NotNull ResourceLocation getPluginUid() {
        return WoldsVaults.id("wolds_jei_integration");
    }

    public void registerRecipeCatalysts(IRecipeCatalystRegistration registration) {
        registration.addRecipeCatalyst(new ItemStack(ModItems.ENIGMA_EGG), ENIGMA_EGG);
        registration.addRecipeCatalyst(new ItemStack(ModItems.OMEGA_BOX), OMEGA_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.GEM_BOX), GEM_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.SUPPLY_BOX), SUPPLY_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.AUGMENT_BOX), AUGMENT_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.INSCRIPTION_BOX), INSCRIPTION_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.CATALYST_BOX), CATALYST_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModItems.VAULTAR_BOX), VAULTAR_BOX);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_ARENA), VA_ARENA_STATUE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_GIFT), VA_GIFT_STATUE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_GIFT_MEGA), VA_MEGA_GIFT_STATUE);
        registration.addRecipeCatalyst(new ItemStack(ModBlocks.LOOT_STATUE_VAULT), VA_VAULT_STATUE);
    }

    @Override
    public void registerCategories(IRecipeCategoryRegistration registration) {
        IGuiHelper guiHelper = registration.getJeiHelpers().getGuiHelper();
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, ENIGMA_EGG, ModItems.ENIGMA_EGG));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, OMEGA_BOX, ModItems.OMEGA_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, GEM_BOX, ModItems.GEM_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, SUPPLY_BOX, ModItems.SUPPLY_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, AUGMENT_BOX, ModItems.AUGMENT_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, INSCRIPTION_BOX, ModItems.INSCRIPTION_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, CATALYST_BOX, ModItems.CATALYST_BOX));
        registration.addRecipeCategories(makeLootInfoCategory(guiHelper, VAULTAR_BOX, ModItems.VAULTAR_BOX));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_ARENA_STATUE, ModBlocks.LOOT_STATUE_ARENA));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_GIFT_STATUE, ModBlocks.LOOT_STATUE_GIFT));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_MEGA_GIFT_STATUE, ModBlocks.LOOT_STATUE_GIFT_MEGA));
        registration.addRecipeCategories(makeLabeledLootInfoCategory(guiHelper, VA_VAULT_STATUE, ModBlocks.LOOT_STATUE_VAULT));
    }

    @Override
    public void registerRecipes(IRecipeRegistration registration) {
        registration.addRecipes(ENIGMA_EGG, getFromPool(ModConfigs.ENIGMA_EGG.POOL));
        registration.addRecipes(OMEGA_BOX, getFromPool(ModConfigs.OMEGA_BOX.POOL));
        registration.addRecipes(GEM_BOX, getFromPool(ModConfigs.GEM_BOX.POOL));
        registration.addRecipes(SUPPLY_BOX, getFromPool(ModConfigs.SUPPLY_BOX.POOL));
        registration.addRecipes(AUGMENT_BOX, getFromPool(ModConfigs.AUGMENT_BOX.POOL));
        registration.addRecipes(INSCRIPTION_BOX, getFromPool(ModConfigs.INSCRIPTION_BOX.POOL));
        registration.addRecipes(CATALYST_BOX, getFromPool(ModConfigs.CATALYST_BOX.POOL));
        registration.addRecipes(VAULTAR_BOX, getFromPool(ModConfigs.VAULTAR_BOX.POOL));
        registration.addRecipes(VA_ARENA_STATUE, getStatueLoot(Configs.STATUE_LOOT_ARENA));
        registration.addRecipes(VA_GIFT_STATUE, getStatueLoot(Configs.STATUE_LOOT_GIFT));
        registration.addRecipes(VA_MEGA_GIFT_STATUE, getStatueLoot(Configs.STATUE_LOOT_MEGA_GIFT));
        registration.addRecipes(VA_VAULT_STATUE, getStatueLoot(Configs.STATUE_LOOT_VAULT));
    }

    @Override
    public void registerGuiHandlers(IGuiHandlerRegistration registration) {
        registration.addGuiScreenHandler(AbstractSkillTabElementContainerScreen.class, screen -> null);
    }

    private static <T extends AbstractStatueLootConfig> List<LabeledLootInfo> getStatueLoot(T lootConfig) {
        List<LabeledLootInfo> toReturn = new ArrayList<>();
        List<ItemStack> items = new ArrayList<>();
        int interval = lootConfig.getInterval();
        int minCount = lootConfig.getRollRange().getMin();
        int maxCount = lootConfig.getRollRange().getMax();
        int totalWeight = lootConfig.getDrops().getTotalWeight();
        lootConfig.getDrops().forEach((product, weight) ->
                items.add(formatItemStack(product.generateItemStack(), product.amountMin, product.amountMax, weight.intValue(), totalWeight)));
        toReturn.add(LabeledLootInfo.of(items,
                new TextComponent("Interval: " + interval),
                new TextComponent("Count: " + minCount + " - " + maxCount)
        ));
        return toReturn;
    }

    // TODO: When the next version of JEVH comes out, this method will be public and we can just use that
    private static ItemStack formatItemStack(ItemStack item, int amountMin, int amountMax, double weight, double totalWeight) {
        ItemStack result = item.copy();
        if (item.isEmpty()) {
            result = new ItemStack(Items.BARRIER);
            result.setHoverName(new TextComponent("Nothing"));
        }
        result.setCount(amountMax);
        double chance =  weight / totalWeight * 100;
        CompoundTag nbt = result.getOrCreateTagElement("display");
        ListTag list = nbt.getList("Lore", 8);
        MutableComponent chanceLabel = new TextComponent("Chance: ");
        chanceLabel.append(String.format("%.2f", chance));
        chanceLabel.append("%");
        list.add(StringTag.valueOf(Component.Serializer.toJson(chanceLabel.withStyle(ChatFormatting.YELLOW))));
        if (amountMin != amountMax) {
            MutableComponent countLabel = new TextComponent("Count: ");
            countLabel.append(amountMin + " - " + amountMax);
            list.add(StringTag.valueOf(Component.Serializer.toJson(countLabel)));
        }
        nbt.put("Lore", list);
        return result;
    }
}
