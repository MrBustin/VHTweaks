package xyz.iwolfking.woldsvaults.items;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import xyz.iwolfking.woldsvaults.init.ModCreativeTabs;

public class BasicItem extends Item {

    public BasicItem(ResourceLocation id) {
        super((new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS));
        this.setRegistryName(id);
    }
}
