package xyz.iwolfking.woldsvaults.mixin.the_vault.custom;

import com.llamalad7.mixinextras.sugar.Local;
import iskallia.vault.core.event.CommonEvents;
import iskallia.vault.core.event.common.EntityDamageBlockEvent;
import iskallia.vault.core.event.common.EntityStunnedEvent;
import iskallia.vault.event.ActiveFlags;
import iskallia.vault.event.GearAttributeEvents;
import iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger;
import iskallia.vault.init.ModGearAttributes;
import iskallia.vault.snapshot.AttributeSnapshot;
import iskallia.vault.snapshot.AttributeSnapshotHelper;
import iskallia.vault.util.EffectInstances;
import iskallia.vault.util.EntityHelper;
import iskallia.vault.util.Entropy;
import iskallia.vault.util.damage.VesselMechanicDamageSource;
import iskallia.vault.util.calc.BlockChanceHelper;
import iskallia.vault.util.calc.EffectDurationHelper;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.init.ModEffects;
import xyz.iwolfking.woldsvaults.init.ModSounds;
import xyz.iwolfking.woldsvaults.mixin.LivingEntityAccessor;
import xyz.iwolfking.woldsvaults.talent.VoltaicDistanceTalent;


@Mixin (value = GearAttributeEvents.class, remap = false)
public class MixinGearAttributeEvents {

    // Leave VH4's normal/half-block dispatch intact; Safer Spaces is a separate full-hit ward.
    @Inject(method = "blockAttack", at = @At("HEAD"), cancellable = true)
    private static void blockWithSaferSpaces(LivingAttackEvent event, CallbackInfo ci) {
        LivingEntity attacked = event.getEntityLiving();
        DamageSource source = event.getSource();
        if (attacked.getLevel().isClientSide() || source.isBypassInvul()
                || VesselMechanicDamageSource.isUnreducible(source) || !attacked.hasEffect(ModEffects.SAFER_SPACE)) return;

        MobEffectInstance ward = attacked.getEffect(ModEffects.SAFER_SPACE);
        int amplifier = ward.getAmplifier();
        if (amplifier >= 255) {
            CommonEvents.ENTITY_DAMAGE_BLOCK.invoke(new EntityDamageBlockEvent.Data(true, source, attacked));
        } else {
            float blockChance = AttributeSnapshotHelper.canHaveSnapshot(attacked) ? BlockChanceHelper.getBlockChance(attacked) : 0.0F;
            event.setCanceled(true);
            ((LivingEntityAccessor) attacked).setLastHurt(6.9F * amplifier);
            attacked.invulnerableTime = attacked.invulnerableDuration;
            CommonEvents.ENTITY_DAMAGE_BLOCK.invoke(new EntityDamageBlockEvent.Data(false, source, attacked));
            int unsafeDuration = (int) (200 * (1.0F - blockChance));
            attacked.removeEffect(ModEffects.SAFER_SPACE);
            if (amplifier > 0) attacked.addEffect(new MobEffectInstance(ModEffects.SAFER_SPACE, ward.getDuration() + unsafeDuration, amplifier - 1, true, true, true));
            attacked.addEffect(new MobEffectInstance(ModEffects.SAFER_SPACE, unsafeDuration, 255, true, false, false));
            if (attacked instanceof Player player) player.playNotifySound(ModSounds.SAFERSPACES_PROC, SoundSource.PLAYERS, 0.4F, 1.0F);
            attacked.playSound(ModSounds.SAFERSPACES_PROC, 0.4F, 1.0F);
        }
        ci.cancel();
    }

    @Inject(method = "rollAndPlayBlock", at = @At("HEAD"), cancellable = true)
    private static void skipBlockDuringSaferSpaces(LivingEntity attacked, DamageSource source,
                                                  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> cir) {
        if (attacked.hasEffect(ModEffects.SAFER_SPACE)) cir.setReturnValue(false);
    }

    @com.llamalad7.mixinextras.injector.ModifyExpressionValue(method = "rollAndPlayBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;isEmpty()Z", remap = true))
    private static boolean allowShieldlessBlocking(boolean empty) {
        return false;
    }

    // VH 4.3: legacy triggerAoEAttack is removed; CleaveSweep/lucky-hit owns cleave now.
//     /**
//      * @author aida
//      * @reason add activeflag checks to cleave
//      */
//     @Inject(method = "triggerAoEAttack", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/damagesource/DamageSource;getEntity()Lnet/minecraft/world/entity/Entity;", shift = At.Shift.AFTER), cancellable = true, remap = true)
//     private static void triggerAoEAttack(LivingHurtEvent event, CallbackInfo ci) {
//         if(ActiveFlags.IS_SMITE_ATTACKING.isSet() && !ActiveFlags.IS_SMITE_BASE_ATTACKING.isSet())
//             ci.cancel();
//     }
//
//
    /**
     * @author aida
     * @reason chain falloff reduction stat
     */
    @ModifyConstant(method = "triggerChainAttack", constant = @Constant(floatValue = 0.5f))
    private static float changeChainAttackFalloff(float constant, @Local(ordinal = 0) LivingEntity attacker) {
        return constant * (1+AttributeSnapshotHelper.getInstance().getSnapshot(attacker).getAttributeValue(xyz.iwolfking.woldsvaults.init.ModGearAttributes.CHAINING_DAMAGE, VaultGearAttributeTypeMerger.floatSum()));
    }

    @Inject(method = "onSuccessfulBlock", at = @At("TAIL"))
    private static void stunOnBlock(EntityDamageBlockEvent.Data data, CallbackInfo ci) {

        if (!(data.getAttacked() instanceof ServerPlayer player)) return;
        if (!AttributeSnapshotHelper.canHaveSnapshot(player)) return;

        AttributeSnapshot snapshot = AttributeSnapshotHelper.getInstance().getSnapshot(player);

        Entity src = data.getDamageSource().getEntity();
        if (!(src instanceof LivingEntity attacker)) return;


        float stunChance = (Float) snapshot.getAttributeValue(
                xyz.iwolfking.woldsvaults.init.ModGearAttributes.STUNNING_BLOCK,
                iskallia.vault.gear.attribute.type.VaultGearAttributeTypeMerger.floatSum()
        );


        if (stunChance > 0.0F && Entropy.canExecute(player, Entropy.Stat.BLOCK_GLACIAL_PRISON, stunChance)) {


            int duration = 30; // tweak later
            duration = (int) EffectDurationHelper.adjustEffectDurationFloor(player, (float) duration);

            attacker.addEffect(EffectInstances.stunning(duration));


            CommonEvents.ENTITY_STUNNED.invoke(new EntityStunnedEvent.Data(player, attacker));
        }
    }

    @Redirect(
            method = "lambda$triggerKnockbackAttack$11",
            at = @At(
                    value = "INVOKE",
                    target = "Liskallia/vault/util/EntityHelper;knockbackIgnoreResist(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/LivingEntity;F)V"
            )
    )
    private static void increaseShockingHitKnockback(LivingEntity target, LivingEntity attacker, float strength) {
        float distanceIncrease = attacker instanceof Player player ? VoltaicDistanceTalent.getShockingDistanceIncrease(player) : 0.0F;
        EntityHelper.knockbackIgnoreResist(target, attacker, strength + distanceIncrease);
    }

    @Redirect(method = "lambda$triggerEffectCloudsActive$15", at = @At(value = "INVOKE", target = "Liskallia/vault/util/Entropy;canExecute(Lnet/minecraft/world/entity/Entity;Liskallia/vault/util/Entropy$Stat;F)Z"))
    private static boolean addEffectCloudChanceFromAttributeActive(Entity entity, Entropy.Stat stat, float chance) {
        if(entity instanceof LivingEntity living && living instanceof Player) {
            float increasedEffectCloudChance = AttributeSnapshotHelper.getInstance().getSnapshot(living).getAttributeValue(xyz.iwolfking.woldsvaults.init.ModGearAttributes.INCREASED_EFFECT_CLOUD_CHANCE, VaultGearAttributeTypeMerger.floatSum());
            return Entropy.canExecute(entity, stat, chance + increasedEffectCloudChance);
        }

        return Entropy.canExecute(entity, stat, chance);
    }
}
