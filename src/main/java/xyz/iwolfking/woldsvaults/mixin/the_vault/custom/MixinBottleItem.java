package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import iskallia.vault.core.random.RandomSource;
import iskallia.vault.init.ModConfigs;
import iskallia.vault.item.bottle.BottleItem;
import iskallia.vault.item.core.DataInitializationItem;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(value = BottleItem.class, remap = false)
public abstract class MixinBottleItem implements DataInitializationItem {
    @Override
    public void initialize(ItemStack stack, RandomSource random) {
        if (stack.hasTag() && stack.getTag().contains("VaultRoyaleVial")) {
            BottleItem.setCharges(stack, random.nextInt(ModConfigs.POTION.getTier(0).getCharges() + 1));
            var effects = ModConfigs.VAULT_ALCHEMY_TABLE.getEffects();
            if (!effects.isEmpty() && random.nextFloat() < 0.8F) {
                var effect = effects.get(random.nextInt(effects.size()));
                int roll = effect.getRollMin() + random.nextInt(effect.getRollMax() - effect.getRollMin() + 1);
                BottleItem.setInfused(stack, new BottleItem.Infusion(effect.getEffect(), roll));
            }
        }
    }
}
