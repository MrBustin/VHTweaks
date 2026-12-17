package xyz.iwolfking.woldsvaults.api.data;

import com.google.common.base.Suppliers;
import iskallia.vault.gear.attribute.VaultGearAttribute;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import xyz.iwolfking.vhapi.api.registry.VaultGearRegistry;
import xyz.iwolfking.woldsvaults.WoldsVaults;
import xyz.iwolfking.woldsvaults.api.util.VaultGearUtils;
import xyz.iwolfking.woldsvaults.init.ModItems;
import xyz.iwolfking.woldsvaults.util.VaultGearAttributeHelper;

import java.util.LinkedList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class WoldConstants {
    public static final List<Item> ALL_WOLD_MAINHANDS = List.of(ModItems.BATTLESTAFF, ModItems.RANG, ModItems.TRIDENT);
    public static final List<Item> ALL_WOLD_OFFHANDS = List.of(ModItems.PLUSHIE, ModItems.LOOT_SACK);
    public static final List<Item> ALL_WOLD_GEAR = Stream.concat(ALL_WOLD_MAINHANDS.stream(), ALL_WOLD_OFFHANDS.stream()).toList();


    public static List<ItemStack> getVCIRStacks() {
        List<ItemStack> gearStacks = new LinkedList<>();
        ALL_WOLD_GEAR.forEach(item -> {
            VaultGearRegistry.customGearRegistry.get().forEach(customVaultGearRegistryEntry -> {
                if(customVaultGearRegistryEntry.getRegistryName().getNamespace().equals(WoldsVaults.MOD_ID) && customVaultGearRegistryEntry.getRegistryItem().equals(item)) {
                    gearStacks.add(VaultGearUtils.gearWithTransmog(new ItemStack(item), customVaultGearRegistryEntry.getDynamicModelRegistry().getIds().toArray(new ResourceLocation[]{})[0]));
                }
            });
        });
        return gearStacks;
    }
}
