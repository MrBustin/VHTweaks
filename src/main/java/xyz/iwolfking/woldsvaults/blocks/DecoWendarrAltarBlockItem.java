package xyz.iwolfking.woldsvaults.blocks;

import iskallia.vault.core.vault.influence.VaultGod;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TranslatableComponent;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.woldsvaults.init.ModBlocks;
import xyz.iwolfking.woldsvaults.init.ModCreativeTabs;

import javax.annotation.Nonnull;

public class DecoWendarrAltarBlockItem extends BlockItem {

    public DecoWendarrAltarBlockItem() {
        super(ModBlocks.DECO_WENDARR_ALTAR_BLOCK, new Item.Properties().tab(ModCreativeTabs.WOLDS_VAULTS));
    }

    public static ItemStack fromType(VaultGod god) {
        ItemStack stack = new ItemStack(ModBlocks.DECO_WENDARR_ALTAR_BLOCK);
        stack.getOrCreateTag().putString("god", god.getName().toLowerCase());
        return stack;
    }

    @Nonnull
    public Component getName(ItemStack itemStack) {
        CompoundTag nbt = itemStack.getTag();
        if (nbt != null && nbt.contains("god", 8)) {
            String god = nbt.getString("god");
            String var10002 = itemStack.getItem().getDescriptionId();
            return new TranslatableComponent(var10002 + "." + god);
        } else {
            return super.getName(itemStack);
        }
    }
}
