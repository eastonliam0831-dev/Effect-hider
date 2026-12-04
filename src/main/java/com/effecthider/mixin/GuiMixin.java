package com.effecthider.mixin;

import com.effecthider.EffectHiderConfig;
import com.effecthider.EffectScaler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks the vanilla status effect HUD (the icons at the top right).
 *
 * In 26.2+ the in-game overlay moved from Gui to the new Hud class, and the method is Hud.extractEffects.
 * Older versions used Gui.extractEffects / Gui.renderEffects, so those are listed too.
 *
 * Everything here is optional (@Pseudo + require = 0): a class or method that does not exist in the running
 * version is skipped instead of crashing the game.
 */
@Pseudo
@Mixin(targets = {
        "net.minecraft.client.gui.Hud",
        "net.minecraft.client.gui.Gui"
})
public abstract class GuiMixin {

    @Inject(method = {"extractEffects", "renderEffects"}, at = @At("HEAD"), cancellable = true, require = 0)
    private void effecthider$before(@Coerce Object graphics, @Coerce Object tracker, CallbackInfo ci) {
        EffectHiderConfig cfg = EffectHiderConfig.get();
        switch (cfg.mode) {
            case HIDDEN -> ci.cancel();
            case SHRUNK -> EffectScaler.push(graphics, cfg.scalePercent);
            default -> {
            }
        }
    }

    @Inject(method = {"extractEffects", "renderEffects"}, at = @At("RETURN"), require = 0)
    private void effecthider$after(@Coerce Object graphics, @Coerce Object tracker, CallbackInfo ci) {
        EffectScaler.pop();
    }
}
