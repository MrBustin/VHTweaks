package xyz.iwolfking.woldsvaults.network.message;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkEvent;
import xyz.iwolfking.woldsvaults.world.data.DiscoveredCapesData;

import javax.annotation.Nullable;
import java.util.function.Supplier;

public record SelectCapeMessage(@Nullable String capeId, boolean enabled) {

    public static void encode(SelectCapeMessage message, FriendlyByteBuf buffer) {
        buffer.writeBoolean(message.capeId != null);
        if (message.capeId != null) {
            buffer.writeUtf(message.capeId);
        }
        buffer.writeBoolean(message.enabled);
    }

    public static SelectCapeMessage decode(FriendlyByteBuf buffer) {
        String capeId = buffer.readBoolean() ? buffer.readUtf() : null;
        return new SelectCapeMessage(capeId, buffer.readBoolean());
    }

    public static void handle(SelectCapeMessage message, Supplier<NetworkEvent.Context> contextSupplier) {
        NetworkEvent.Context context = contextSupplier.get();
        context.enqueueWork(() -> {
            ServerPlayer player = context.getSender();
            if (player == null) {
                return;
            }

            DiscoveredCapesData data = DiscoveredCapesData.get(player.getLevel());
            if (message.capeId == null || message.capeId.isEmpty()) {
                data.setSelectedCape(player.getUUID(), null);
                data.setCapeEnabled(player.getUUID(), false);
            } else if (data.hasDiscoveredCape(player.getUUID(), message.capeId)) {
                data.setSelectedCape(player.getUUID(), message.capeId);
                data.setCapeEnabled(player.getUUID(), message.enabled);
            }
        });
        context.setPacketHandled(true);
    }
}
