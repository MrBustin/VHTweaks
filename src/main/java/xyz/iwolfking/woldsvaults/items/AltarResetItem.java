package xyz.iwolfking.woldsvaults.items;

import com.github.alexthe666.alexsmobs.misc.AMSoundRegistry;
import iskallia.vault.altar.AltarInfusionRecipe;
import iskallia.vault.altar.AltarRecipeKind;
import iskallia.vault.block.entity.VaultAltarTileEntity;
import iskallia.vault.item.BasicItem;
import iskallia.vault.world.data.PlayerVaultAltarData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.jetbrains.annotations.NotNull;
import xyz.iwolfking.woldsvaults.mixin.accessors.VaultAltarTileEntityAccessor;

import java.util.List;

public class AltarResetItem extends BasicItem {
    public AltarResetItem(ResourceLocation id, Properties properties) {
        super(id, properties);
    }

    @Override
    public @NotNull InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        ItemStack stackInHand = context.getItemInHand();
        if(level.isClientSide) {
            return InteractionResult.PASS;
        }
        BlockEntity clickedBLock = level.getBlockEntity(context.getClickedPos());
        if(clickedBLock instanceof VaultAltarTileEntity altar
                && context.getPlayer() instanceof ServerPlayer player
                && player.getUUID().equals(altar.getOwner())
                && stackInHand.getItem() instanceof AltarResetItem) {
            if(altar.getAltarState().equals(VaultAltarTileEntity.AltarState.ACCEPTING)) {
                if(AltarResetItem.resetAltar(player)) {
                    stackInHand.shrink(1);
                    level.playSound(null, context.getClickedPos(), AMSoundRegistry.COSMAW_IDLE, SoundSource.PLAYERS, 1.0F, 1.0F);
                    return InteractionResult.CONSUME;
                }
                else {
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    public static boolean resetAltar(ServerPlayer player) {
        ServerLevel level = player.getLevel();
        PlayerVaultAltarData data = PlayerVaultAltarData.get(level);
        List<VaultAltarTileEntity> altars = data.getAltars(player.getUUID()).stream()
                .filter(level::isLoaded)
                .map(level::getBlockEntity)
                .filter(VaultAltarTileEntity.class::isInstance)
                .map(VaultAltarTileEntity.class::cast)
                .filter(altar -> player.getUUID().equals(altar.getOwner()))
                .toList();
        if (altars.stream().anyMatch(altar -> altar.getAltarState() == VaultAltarTileEntity.AltarState.INFUSING)) {
            return false;
        }
        List<VaultAltarTileEntity> accepting = altars.stream()
                .filter(altar -> altar.getAltarState() == VaultAltarTileEntity.AltarState.ACCEPTING)
                .toList();
        if (accepting.isEmpty()) return false;

        // Reset every participating recipe before generating any shared replacement.
        accepting.forEach(altar -> ((VaultAltarTileEntityAccessor) altar).invokeResetAltar(level));
        for (VaultAltarTileEntity altar : accepting) {
            AltarInfusionRecipe recipe = AltarRecipeKind.of(altar.getInput())
                    .getOrCreateRecipe(data, player, altar.getBlockPos(), altar.getInput());
            altar.setRecipe(recipe);
            // VH 4.3: sendUpdates now drives VaultAltarDisplayState.
            // ((VaultAltarTileEntityAccessor) altar).invokeUpdateDisplayedIndex(recipe);
            altar.setAltarState(VaultAltarTileEntity.AltarState.ACCEPTING);
            altar.sendUpdates();
        }
        return true;
    }

    // VH 4.3: unused single-altar helper retained; recipe kinds are handled above.
//     private static void regenerateAltar(VaultAltarTileEntity altar, ServerPlayer player, AltarInfusionRecipe recipe) {
//         PlayerVaultAltarData altarData = PlayerVaultAltarData.get(player.getLevel());
//         if(altar.getOwner().equals(player.getUUID())) {
//             if(altar.getAltarState().equals(VaultAltarTileEntity.AltarState.IDLE)) {
//                 altar.setRecipe(recipe);
//                 // VH 4.3: sendUpdates synchronizes the recipe to VaultAltarDisplayState.
//                 // ((VaultAltarTileEntityAccessor)altar).invokeUpdateDisplayedIndex(recipe);
//                 altar.setAltarState(VaultAltarTileEntity.AltarState.ACCEPTING);
//                 altar.sendUpdates();
//             }
//         }
//     }
//
//
}
