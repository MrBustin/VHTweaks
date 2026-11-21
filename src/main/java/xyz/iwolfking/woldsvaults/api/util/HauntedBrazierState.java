package xyz.iwolfking.woldsvaults.api.util;

import iskallia.vault.block.entity.MonolithTileEntity;
import iskallia.vault.core.vault.modifier.spi.VaultModifier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import java.util.LinkedHashMap;
import java.util.Map;

/** Haunted braziers retain their original modifier rolls alongside VH4's normal brazier state. */
public final class HauntedBrazierState {
    public static final String KEY = "woldsvaults:haunted_brazier";
    private final MonolithTileEntity tile;
    private final CompoundTag tag;

    private HauntedBrazierState(MonolithTileEntity tile) {
        this.tile = tile;
        if (!tile.getTileData().contains(KEY)) tile.getTileData().put(KEY, new CompoundTag());
        this.tag = tile.getTileData().getCompound(KEY);
    }

    public static HauntedBrazierState of(MonolithTileEntity tile) { return new HauntedBrazierState(tile); }
    public boolean isGenerated() { return tag.getBoolean("Generated"); }
    public boolean isOverStacking() { return tag.getBoolean("OverStacking"); }
    public void setGenerated(boolean value) { tag.putBoolean("Generated", value); tile.syncToClients(); }
    public void setOverStacking(boolean value) { tag.putBoolean("OverStacking", value); tile.syncToClients(); }
    public Map<ResourceLocation, Integer> getModifiers() {
        Map<ResourceLocation, Integer> result = new LinkedHashMap<>();
        CompoundTag modifiers = tag.getCompound("Modifiers");
        for (String key : modifiers.getAllKeys()) {
            ResourceLocation id = ResourceLocation.tryParse(key);
            if (id != null) result.put(id, modifiers.getInt(key));
        }
        return result;
    }
    public void addModifier(VaultModifier<?> modifier) {
        CompoundTag modifiers = tag.getCompound("Modifiers");
        String id = modifier.getId().toString();
        modifiers.putInt(id, modifiers.getInt(id) + 1);
        tag.put("Modifiers", modifiers);
        tile.syncToClients();
    }
    public void removeModifiers() { tag.remove("Modifiers"); tile.syncToClients(); }
}
