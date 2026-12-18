package xyz.iwolfking.woldsvaults.items;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import xyz.iwolfking.woldsvaults.init.ModCreativeTabs;

public class BasicFoodItem extends Item {

    public BasicFoodItem(ResourceLocation id, FoodProperties foodProperties) {
        super((new Item.Properties()).tab(ModCreativeTabs.WOLDS_VAULTS).food(foodProperties).stacksTo(64));
        this.setRegistryName(id);
    }
}
