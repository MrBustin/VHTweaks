package xyz.iwolfking.woldsvaults.mixin.the_vault;

import iskallia.vault.client.gui.screen.player.StatisticsElementContainerScreenData;
import iskallia.vault.client.gui.screen.player.stats.PlayerStatEntry;
import iskallia.vault.gear.attribute.VaultGearAttribute;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import xyz.iwolfking.woldsvaults.gear.attribute.ModAttributeLimitHelper;
import xyz.iwolfking.woldsvaults.init.ModGearAttributes;
import java.util.List;

@Mixin(value = StatisticsElementContainerScreenData.class, remap = false)
public abstract class MixinStatisticsElementContainerScreenData {
    @Shadow @Final protected Player player;
    @Shadow private PlayerStatEntry stat(VaultGearAttribute<?> attribute) { throw new AssertionError(); }

    @Inject(method = "getStatListPlayer", at = @At("RETURN"))
    private void addNewDamageStats(CallbackInfoReturnable<List<PlayerStatEntry>> cir) {
        List<PlayerStatEntry> result = cir.getReturnValue();
        result.add(stat(ModGearAttributes.AP_SCALING_DAMAGE));
        result.add(stat(ModGearAttributes.CHAINING_DAMAGE));
        result.add(stat(ModGearAttributes.CHANNELING_CHANCE));
        result.add(stat(ModGearAttributes.ECHOING_CHANCE));
        result.add(stat(ModGearAttributes.ECHOING_DAMAGE).withCap(() -> ModAttributeLimitHelper.getEchoingDamageLimit(player)));
        result.add(stat(ModGearAttributes.HEXING_CHANCE));
        result.add(stat(ModGearAttributes.EXECUTION_DAMAGE));
        result.add(stat(ModGearAttributes.REAVING_DAMAGE));
        result.add(stat(ModGearAttributes.MANA_COST_REDUCTION).withCap(() -> ModAttributeLimitHelper.getManaCostReductionLimit(player)));
    }
}
