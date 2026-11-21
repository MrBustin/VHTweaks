package xyz.iwolfking.woldsvaults.mixin.chain_thorns;

import iskallia.vault.entity.entity.PetEntity;
import iskallia.vault.skill.ability.effect.ShellQuillAbility;
import iskallia.vault.util.EntityHelper;
import iskallia.vault.util.calc.AreaOfEffectHelper;
import iskallia.vault.util.damage.ThornsReflectDamageSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Comparator;
import java.util.List;

@Mixin(value = ShellQuillAbility.class, remap = false)
public abstract class MixinShellQuillAbility {
    @Inject(method = "doQuill", at = @At("HEAD"), cancellable = true)
    private static void centerThornsAroundEntity(Player player, float reflectedDamage, int quillCount, int quillstormMobs, CallbackInfo ci) {
        LivingEntity source = xyz.iwolfking.woldsvaults.util.QuillTargetContext.SOURCE.get();
        if (source == null || !(player instanceof net.minecraft.server.level.ServerPlayer serverPlayer)) return;
        var ability = iskallia.vault.world.data.PlayerAbilitiesData.get(serverPlayer.getLevel()).getAbilities(player)
                .getAll(ShellQuillAbility.class, iskallia.vault.skill.base.Skill::isUnlocked).stream().findFirst();
        if (ability.isEmpty()) return;
        vaultAdditions$doQuill(player, source, ability.get(), reflectedDamage, quillCount, quillstormMobs);
        ci.cancel();
    }
    @Unique
    private static void vaultAdditions$doQuill(Player player, LivingEntity source, ShellQuillAbility ability, float reflectedDamage, int quillCount, int quillstormMobs) {
        DamageSource src = ThornsReflectDamageSource.of(player);
        float chainRange = AreaOfEffectHelper.adjustAreaOfEffect(player, ability, 5.0F);
        List<Mob> nearby = EntityHelper.getNearby(player.getLevel(), source.blockPosition(), chainRange, Mob.class);
        nearby.removeIf(mob -> mob instanceof PetEntity || mob.isInvulnerableTo(src));
        if (nearby.isEmpty()) {
            return;
        }

        nearby.sort(Comparator.comparing(e -> e.distanceTo(source)));
        nearby = nearby.subList(0, Math.min(quillCount + quillstormMobs, nearby.size()));
        float multiplier = 0.5F;

        for (int index = 0; index < nearby.size(); index++) {
            Mob mob = nearby.get(index);
            Vec3 movement = mob.getDeltaMovement();
            mob.hurt(src, reflectedDamage * (index < quillCount ? multiplier : 0.5F));
            mob.setDeltaMovement(movement);
            if (index + 1 < quillCount) {
                multiplier *= 0.5F;
            }
        }
    }

}
