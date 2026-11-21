package xyz.iwolfking.woldsvaults.util;

import net.minecraft.world.entity.LivingEntity;

public final class QuillTargetContext {
    public static final ThreadLocal<LivingEntity> SOURCE = new ThreadLocal<>();
    private QuillTargetContext() {}
}
