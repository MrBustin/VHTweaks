package xyz.iwolfking.woldsvaults.mixin.patreon;

import iskallia.vault.block.TransmogTableBlock;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.configs.Configs;

import java.util.function.Predicate;
import xyz.iwolfking.vhapi.config.VHAPIConfig;

@Mixin(value = TransmogTableBlock.class, remap = false)
public class MixinTransmogTableBlock {
    @Inject(method = "canTransmogModel(Lnet/minecraft/world/entity/player/Player;Ljava/util/function/Predicate;Lnet/minecraft/resources/ResourceLocation;)Z", at = @At("RETURN"), cancellable = true)
    private static void addConfiguredUuidAccess(Player player, Predicate<ResourceLocation> isDiscovered,
                                                ResourceLocation modelId, CallbackInfoReturnable<Boolean> cir) {
        // VHAPI 6.1.1's Collection-only hook is disabled in the companion jar.
        // Preserve its config option on the native Predicate overload used by 4.3.
        if (!cir.getReturnValue() && ((VHAPIConfig.SERVER.allowPatreonUnlocks.get() && isDiscovered.test(modelId))
                || Configs.TRANSMOG_UNLOCKS.hasAccess(player, modelId))) {
            cir.setReturnValue(true);
        }
    }

//    @Inject(method = "canTransmogModel", at = @At("HEAD"), cancellable = true)
//    private static void preventPatreonCheck(Player player, Collection<ResourceLocation> discoveredModelIds, ResourceLocation modelId, CallbackInfoReturnable<Boolean> cir) {
//        cir.setReturnValue(discoveredModelIds.contains(modelId));
//    }
}
