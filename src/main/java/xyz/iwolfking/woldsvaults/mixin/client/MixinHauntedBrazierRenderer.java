package xyz.iwolfking.woldsvaults.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import iskallia.vault.block.entity.GreedMatrixTileEntity;
import iskallia.vault.block.entity.MonolithTileEntity;
import iskallia.vault.block.render.BlockHoverText;
import iskallia.vault.block.render.HoverTextProfiles;
import iskallia.vault.block.render.MonolithRenderer;
import iskallia.vault.core.vault.modifier.registry.VaultModifierRegistry;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextComponent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.api.util.HauntedBrazierState;
import java.util.ArrayList;
import java.util.List;

@Mixin(value = MonolithRenderer.class, remap = false)
public abstract class MixinHauntedBrazierRenderer {
    @Inject(method = "render(Liskallia/vault/block/entity/MonolithTileEntity;FLcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/MultiBufferSource;II)V", at = @At("TAIL"))
    private void drawHauntedModifiers(MonolithTileEntity tile, float partialTicks, PoseStack pose,
                                      MultiBufferSource buffer, int light, int overlay, CallbackInfo ci) {
        if (tile.getBlessing().isPresent()
                || !tile.getTileData().contains(HauntedBrazierState.KEY)
                || !GreedMatrixTileEntity.isLookedAtByLocalPlayer(tile.getBlockPos())) return;
        HauntedBrazierState state = HauntedBrazierState.of(tile);
        List<Component> lines = new ArrayList<>();
        if (state.isOverStacking() && !tile.isLit()) lines.add(new TextComponent("Pillage for Loot"));
        state.getModifiers().forEach((id, count) -> VaultModifierRegistry.getOpt(id).ifPresent(modifier -> {
            lines.add(modifier.getChatDisplayNameComponent(count));
            lines.add(new TextComponent(modifier.getDisplayDescriptionFormatted(count)).withStyle(ChatFormatting.GRAY));
        }));
        BlockHoverText.drawCard(pose, buffer, tile.getHoverText(), HoverTextProfiles.BRAZIER,
                tile.getBlockPos(), 1.6, partialTicks, lines.stream().map(BlockHoverText.Line::line).toList());
    }
}
