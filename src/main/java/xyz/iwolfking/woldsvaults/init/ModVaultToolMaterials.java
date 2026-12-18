package xyz.iwolfking.woldsvaults.init;

import iskallia.vault.item.tool.ToolMaterial;
import iskallia.vault.item.tool.ToolType;
import iskallia.vault.item.tool.ToolItem;
import iskallia.vault.config.entry.recipe.ConfigToolRecipe;
import iskallia.vault.config.recipe.ToolRecipesConfig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.server.ServerLifecycleHooks;
import xyz.iwolfking.vhapi.api.events.VaultConfigEvent;
import xyz.iwolfking.vhapi.api.extensions.general.VaultToolMaterialFactory;

public class ModVaultToolMaterials {
    public static ToolMaterial NULLITE;

    public static void init() {
        NULLITE = VaultToolMaterialFactory.INSTANCE.create("NULLITE", "nullite", 100, 60, 9.0F, 4096, 9);
    }

    public static void registerRecipes(VaultConfigEvent.End event) {
        // Run after VHAPI's recipe processors, independently of ModConfigs mixin ordering.
        ToolRecipesConfig config = iskallia.vault.init.ModConfigs.TOOL_RECIPES;
        for (ToolType type : new ToolType[]{ToolType.PICK, ToolType.AXE, ToolType.SHOVEL, ToolType.HAMMER, ToolType.SICKLE}) {
            ConfigToolRecipe recipe = new ConfigToolRecipe(ToolItem.create(NULLITE, type), type, NULLITE);
            if (config.getConfigRecipes().stream().anyMatch(existing -> recipe.getId().equals(existing.getId()))) {
                continue;
            }
            recipe.addInput(new ItemStack(iskallia.vault.init.ModItems.ECHOING_INGOT, 36));
            recipe.addInput(new ItemStack(iskallia.vault.init.ModBlocks.VAULT_BRONZE, 4096));
            recipe.addInput(new ItemStack(ModItems.WOLD_STAR_CHUNK, 3));
            config.getConfigRecipes().add(recipe);
        }

        // Earlier config-load syncs may have sent a list without Nullite, including in singleplayer.
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server != null) {
            server.getPlayerList().getPlayers().forEach(player -> config.syncTo(config, player));
        }
    }
}
