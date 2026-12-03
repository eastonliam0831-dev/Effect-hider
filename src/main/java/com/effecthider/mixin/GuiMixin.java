package com.effecthider.mixin;

import com.effecthider.EffectHiderConfig;
import com.effecthider.EffectScaler;
import net.minecraft.client.gui.Gui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Coerce;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Hooks the vanilla status effect HUD (the icons at the top right).
 * Method names listed: extractEffects (26.2+) and renderEffects (older versions).
 * The graphics and delta tracker arguments are coerced to Object so the exact class names do not matter.
 */
@Mixin(Gui.class)
public abstract class GuiMixin {

    @Inject(method = {"extractEffects", "renderEffects"}, at = @At("HEAD"), cancellable = true, require = 1)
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
