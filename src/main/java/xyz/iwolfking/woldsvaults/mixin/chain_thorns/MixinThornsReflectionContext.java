package xyz.iwolfking.woldsvaults.mixin.chain_thorns;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import iskallia.vault.event.GearAttributeEvents;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import org.spongepowered.asm.mixin.Mixin;
import xyz.iwolfking.woldsvaults.util.QuillTargetContext;

@Mixin(value = GearAttributeEvents.class, remap = false)
public abstract class MixinThornsReflectionContext {
    @WrapMethod(method = "thornsReflectDamage")
    private static void withAttacker(LivingAttackEvent event, Operation<Void> original) {
        LivingEntity previous = QuillTargetContext.SOURCE.get();
        try {
            QuillTargetContext.SOURCE.set(event.getSource().getEntity() instanceof LivingEntity living ? living : null);
            original.call(event);
        } finally {
            if (previous == null) QuillTargetContext.SOURCE.remove();
            else QuillTargetContext.SOURCE.set(previous);
        }
    }
}
