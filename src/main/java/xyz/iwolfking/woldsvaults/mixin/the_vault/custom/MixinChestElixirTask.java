package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import org.spongepowered.asm.mixin.injection.Redirect;
import iskallia.vault.core.vault.objective.elixir.ChestElixirTask;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import iskallia.vault.block.VaultChestBlock;
import iskallia.vault.core.event.CommonEvents;
import iskallia.vault.core.vault.objective.source.ObjectiveSources;
import iskallia.vault.core.vault.stat.VaultChestType;
import iskallia.vault.core.world.storage.VirtualWorld;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import java.util.function.Predicate;

@Mixin(value = ChestElixirTask.class, remap = false)
public abstract class MixinChestElixirTask {

    // Include barrels only for chest elixir tasks; other objective sources keep VH4's filters.
    @Redirect(
            method = "initServer",
            at = @At(value = "INVOKE", target = "Liskallia/vault/core/vault/objective/source/ObjectiveSources;onChestLooted(Ljava/lang/Object;Liskallia/vault/core/world/storage/VirtualWorld;Ljava/util/function/Predicate;Ljava/util/function/Predicate;Liskallia/vault/core/vault/objective/source/ObjectiveSources$Hit;)V")
    )
    private void woldsvaults$countBarrelsForElixir(Object owner, VirtualWorld world,
            Predicate<VaultChestType> typeFilter, Predicate<ServerPlayer> playerFilter, ObjectiveSources.Hit hit) {
        CommonEvents.CHEST_LOOT_GENERATION.post().register(owner, data -> {
            if (data.getPlayer().level == world && playerFilter.test(data.getPlayer())
                    && data.getState().getBlock() instanceof VaultChestBlock chest && typeFilter.test(chest.getType())) {
                hit.accept(data.getPlayer(), Vec3.atCenterOf(data.getPos()));
            }
        });
    }
}
