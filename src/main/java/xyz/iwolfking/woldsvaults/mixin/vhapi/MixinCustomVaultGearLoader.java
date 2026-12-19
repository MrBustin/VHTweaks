package xyz.iwolfking.woldsvaults.mixin.vhapi;

import iskallia.vault.config.gear.VaultGearTierConfig;
import iskallia.vault.init.ModConfigs;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xyz.iwolfking.vhapi.api.loaders.gear.CustomVaultGearLoader;

import java.util.Map;

/** Keep VHAPI's custom gear merges while adopting the VH 4.3 catalogue inputs. */
@Mixin(value = CustomVaultGearLoader.class, remap = false)
public abstract class MixinCustomVaultGearLoader {
    @Redirect(method = "afterConfigsLoad", at = @At(value = "INVOKE",
            target = "Liskallia/vault/config/gear/VaultGearTierConfig;registerConfigs()Ljava/util/Map;"))
    private Map<ResourceLocation, VaultGearTierConfig> registerFromCatalogue() {
        return VaultGearTierConfig.registerConfigs(ModConfigs.GEAR_CATALOGUE, ModConfigs.GEAR_SLOT_TABLE);
    }
}
