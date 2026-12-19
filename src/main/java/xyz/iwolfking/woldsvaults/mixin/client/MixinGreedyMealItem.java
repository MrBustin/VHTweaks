// VH 4.3: GreedyMealItem now checks GREED_BOX for null itself; keep the old guard for reference.
// package xyz.iwolfking.woldsvaults.mixin.client;
//
// import iskallia.vault.init.ModConfigs;
// import iskallia.vault.item.GreedyMealItem;
// import net.minecraft.network.chat.Component;
// import net.minecraft.world.item.ItemStack;
// import net.minecraft.world.item.TooltipFlag;
// import net.minecraft.world.level.Level;
// import org.spongepowered.asm.mixin.Mixin;
// import org.spongepowered.asm.mixin.injection.At;
// import org.spongepowered.asm.mixin.injection.Inject;
// import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
// import java.util.List;
//
// @Mixin(value = GreedyMealItem.class, remap = false)
// public abstract class MixinGreedyMealItem {
//     // Minecraft indexes creative tooltips before VH's common setup initializes GREED_BOX.
//     @Inject(method = "appendHoverText", at = @At("HEAD"), cancellable = true, remap = true)
//     private void deferTooltipUntilConfigLoaded(ItemStack stack, Level level, List<Component> tooltip,
//                                                TooltipFlag flag, CallbackInfo ci) {
//         if (ModConfigs.GREED_BOX == null) ci.cancel();
//     }
// }
