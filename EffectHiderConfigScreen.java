package com.effecthider;

import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.StringWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Plain vanilla widgets only, so there are no extra config library dependencies. */
public class EffectHiderConfigScreen extends Screen {
    private final Screen parent;
    private Button modeButton;
    private Button scaleLabel;
    private Button minus;
    private Button plus;

    public EffectHiderConfigScreen(Screen parent) {
        super(Component.literal("Effect HUD Hider"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        EffectHiderConfig cfg = EffectHiderConfig.get();
        int cx = this.width / 2;
        int y = this.height / 4;

        int titleWidth = this.font.width(this.title);
        this.addRenderableWidget(new StringWidget(cx - titleWidth / 2, 20, titleWidth, 12, this.title, this.font));

        modeButton = this.addRenderableWidget(Button.builder(modeText(), b -> {
            cfg.mode = cfg.mode.next();
            refresh();
        }).bounds(cx - 100, y, 200, 20).build());

        minus = this.addRenderableWidget(Button.builder(Component.literal("-"), b -> {
            cfg.scalePercent = EffectHiderConfig.clamp(cfg.scalePercent - 5);
            refresh();
        }).bounds(cx - 100, y + 28, 20, 20).build());

        scaleLabel = this.addRenderableWidget(Button.builder(scaleText(), b -> {
        }).bounds(cx - 76, y + 28, 152, 20).build());
        scaleLabel.active = false;

        plus = this.addRenderableWidget(Button.builder(Component.literal("+"), b -> {
            cfg.scalePercent = EffectHiderConfig.clamp(cfg.scalePercent + 5);
            refresh();
        }).bounds(cx + 80, y + 28, 20, 20).build());

        this.addRenderableWidget(Button.builder(Component.literal("Done"), b -> this.onClose())
                .bounds(cx - 100, this.height - 40, 200, 20).build());

        refresh();
    }

    private Component modeText() {
        return Component.literal("Effect icons: " + EffectHiderConfig.get().mode.label);
    }

    private Component scaleText() {
        return Component.literal("Shrunk size: " + EffectHiderConfig.get().scalePercent + "%");
    }

    private void refresh() {
        EffectHiderConfig cfg = EffectHiderConfig.get();
        modeButton.setMessage(modeText());
        scaleLabel.setMessage(scaleText());
        boolean shrunk = cfg.mode == EffectHiderConfig.Mode.SHRUNK;
        minus.active = shrunk && cfg.scalePercent > EffectHiderConfig.MIN_SCALE;
        plus.active = shrunk && cfg.scalePercent < EffectHiderConfig.MAX_SCALE;
    }

    @Override
    public void onClose() {
        EffectHiderConfig.save();
        ScreenNav.open(this.parent);
    }
}
