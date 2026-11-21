package xyz.iwolfking.woldsvaults.events.vault;

import iskallia.vault.core.event.Event;

import iskallia.vault.item.bottle.PotionTiers;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;


public class UsedVaultBottleEvent extends Event<UsedVaultBottleEvent, UsedVaultBottleEvent.Data> {
    public UsedVaultBottleEvent() {
    }

    protected UsedVaultBottleEvent(UsedVaultBottleEvent parent) {
        super(parent);
    }

    public UsedVaultBottleEvent createChild() {
        return new UsedVaultBottleEvent(this);
    }

    public Data invoke(Level world, BlockPos pos, ServerPlayer player, ItemStack bottleStack) {
        return this.invoke(new Data(world, pos, player, bottleStack));
    }

    public static class Data {
        private final Level world;
        private final BlockPos pos;
        private final ItemStack bottleStack;

        private final int tierIndex;
        private final ServerPlayer player;
        private boolean cancelled = false;
        private boolean consumeCharge = true;

        public Data(Level world, BlockPos pos, ServerPlayer player, ItemStack bottleStack) {
            this.world = world;
            this.pos = pos;
            this.player = player;
            this.bottleStack = bottleStack;

            this.tierIndex = PotionTiers.tierIndexOf(player);
        }

        public Level getWorld() {
            return this.world;
        }

        public BlockPos getPos() {
            return this.pos;
        }

        public ItemStack getStack() {
            return this.bottleStack;
        }

        public int getTierIndex() {
            return tierIndex;
        }

        public ServerPlayer getDrinker() {
            return player;
        }

        public void setCancelled(boolean cancelled) {
            this.cancelled = cancelled;
        }

        public void setShouldConsumeCharge(boolean shouldConsumeCharge) {
            this.consumeCharge = shouldConsumeCharge;
        }

        public boolean isCancelled() {
            return this.cancelled;
        }

        public boolean shouldConsumeCharge() {
            return this.consumeCharge;
        }
    }
}