// VH 4.3 disabled: empty legacy hook; use the supported registerTab API if restoring the Powers tab.
// package xyz.iwolfking.woldsvaults.mixin.power_crystals;
//
// import iskallia.vault.client.gui.screen.player.element.SkillTabContainerElement;
// import org.spongepowered.asm.mixin.Mixin;
//
// @Mixin(value = SkillTabContainerElement.class, remap = false)
// public class MixinSkillTabContainerElement {
// //    @ModifyVariable(
// //            method = "<init>",
// //            at = @At(value = "STORE"),
// //            ordinal = 0
// //    )
// //    private TextureAtlasRegion[] modifyIcons(TextureAtlasRegion[] icons) {
// //        TextureAtlasRegion[] newIcons;
// //        if(ServerConfigs.SHOW_POWER_MENU.get() || VaultBarOverlay.vaultLevel >= 100) {
// //            newIcons = new TextureAtlasRegion[icons.length + 1];
// //            System.arraycopy(icons, 0, newIcons, 0, icons.length);
// //            newIcons[icons.length] = ScreenTextures.TAB_ICON_ARCHETYPES;
// //            return newIcons;
// //        } else {
// //            return icons;
// //        }
// //    }
// //
// //
// //    @Inject(method = "lambda$new$0(II)V", at = @At("TAIL"))
// //    private static void handleAdditionalIndex(int selectedIndex, int index, CallbackInfo ci) {
// //        if (selectedIndex != index && index == TAB_INDEX) {
// //            ModNetwork.CHANNEL.sendToServer(ServerboundOpenPowersMessage.INSTANCE);
// //        }
// //    }
// }
