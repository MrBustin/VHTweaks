package xyz.iwolfking.woldsvaults.mixin.client;

import iskallia.vault.client.gui.screen.player.looks.LooksScreen;
import iskallia.vault.client.gui.screen.options.ui.OptionsWidgets;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import xyz.iwolfking.woldsvaults.client.gui.screen.CapeSelectionScreen;

@Mixin(value = LooksScreen.class, remap = false)
public abstract class MixinLooksScreen {
    @Shadow @Final private OptionsWidgets widgets;
    @Shadow private int windowLeft() { throw new AssertionError(); }

    @Inject(method = "drawFrame", at = @At("TAIL"))
    private void addCapesButton(CallbackInfo ci) {
        widgets.button("woldsvaults:capes", "Capes", windowLeft(), 247, 60, 18)
                .onClick(() -> Minecraft.getInstance().setScreen(new CapeSelectionScreen((LooksScreen) (Object) this))).draw();
    }
}
