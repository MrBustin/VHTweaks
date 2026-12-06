package xyz.iwolfking.woldsvaults.mixin.the_vault.custom.artisan;

import iskallia.vault.gear.modification.ArtisanActions;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.init.ModGearModifications;
import xyz.iwolfking.woldsvaults.init.ModItems;
import java.util.ArrayList;
import java.util.List;

@Mixin(targets = "iskallia.vault.gear.modification.ArtisanActions$Catalogue", remap = false)
public abstract class MixinArtisanActions {
//    @Shadow @Final @Mutable private static List<ArtisanActions.Action> BUTTONS;
//    @Shadow @Final @Mutable private static List<ArtisanActions.Action> ALL;
//
//    @Inject(method = "<clinit>", at = @At("TAIL"))
//    private static void addCustomFoci(CallbackInfo ci) {
//        List<ArtisanActions.Action> additions = List.of(
//                new ArtisanActions.Action("woldsvaults:blazing_focus", ModItems.BLAZING_FOCUS, ModGearModifications.BLAZING_GEAR_MODIFICATION, ArtisanActions.Group.IMPROVE),
//                new ArtisanActions.Action("woldsvaults:eccentric_focus", ModItems.ECCENTRIC_FOCUS, ModGearModifications.UNUSUAL_GEAR_MODIFICATION, ArtisanActions.Group.IMPROVE),
//                new ArtisanActions.Action("woldsvaults:empowered_fundamental_focus", ModItems.EMPOWERED_FUNDAMENTAL_FOCUS, ModGearModifications.EMPOWERED_FUNDAMENTAL_GEAR_MODIFICATION, ArtisanActions.Group.REROLL));
//        List<ArtisanActions.Action> buttons = new ArrayList<>(BUTTONS);
//        buttons.addAll(additions);
//        BUTTONS = List.copyOf(buttons);
//        List<ArtisanActions.Action> all = new ArrayList<>(ALL);
//        all.addAll(additions);
//        ALL = List.copyOf(all);
//    }
}
