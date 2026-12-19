package xyz.iwolfking.woldsvaults.mixin.the_vault.skills.modifications;

import iskallia.vault.block.entity.AbilitySuppressorTileEntity;
import iskallia.vault.gear.attribute.ability.special.base.SpecialAbilityModification;
import iskallia.vault.gear.etching.EtchingGearAttributes;
import iskallia.vault.gear.etching.EtchingHelper;
import iskallia.vault.gear.etching.ProjectileFan;
import iskallia.vault.skill.ability.AbilityCastOrigin;
import iskallia.vault.init.ModSounds;
import net.minecraft.world.phys.Vec3;
import iskallia.vault.skill.ability.effect.FireballAbility;
import iskallia.vault.skill.ability.effect.spi.core.Ability;
import iskallia.vault.util.ServerScheduler;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.modifiers.gear.special.FireballModification;

@Mixin(value = FireballAbility.class, remap = false)
public abstract class MixinFireballAbility {
    @Shadow private static void shootFireball(ServerPlayer player, Vec3 aimTarget, float yaw, float share, boolean splitByEtching) { throw new AssertionError(); }

    @Inject(method = "lambda$doAction$2", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/level/Level;playSound(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/sounds/SoundEvent;Lnet/minecraft/sounds/SoundSource;FF)V", remap = true))
    private static void woldsvaults$repeatCast(ServerPlayer player, CallbackInfoReturnable<Ability.ActionResult> cir) {
        for (var mod : SpecialAbilityModification.getModifications(player, FireballModification.class)) {
            if (player.level.random.nextFloat() <= mod.value().getValue()) {
                ServerScheduler.INSTANCE.scheduleForPlayer(player, 40, () -> {
                    if (AbilitySuppressorTileEntity.hasAbilitySuppressorAround(player)) return;
                    ProjectileFan trinity = EtchingHelper.getBestEtchingValue(player, EtchingGearAttributes.FIREBALL_SPLIT)
                            .map(share -> new ProjectileFan(2, share)).orElse(ProjectileFan.NONE);
                    Vec3 aimTarget = AbilityCastOrigin.crosshairTarget(player);
                    trinity.shoot(6.0F, (yaw, share, split) -> shootFireball(player, aimTarget, yaw, share, split));
                    player.level.playSound((Player) null, player, ModSounds.FIREBALL_CAST, SoundSource.PLAYERS, 1.0F, 1.0F);
                });
            }
        }
    }
}