package xyz.iwolfking.woldsvaults.init;

import net.minecraft.core.Registry;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import xyz.iwolfking.woldsvaults.WoldsVaults;

public final class ModEntityTags {
    public static final TagKey<EntityType<?>> HAUNTED_BRAZIERS_MOB = TagKey.create(
            Registry.ENTITY_TYPE_REGISTRY, WoldsVaults.id("haunted_braziers_mob"));

    private ModEntityTags() {
    }
}
