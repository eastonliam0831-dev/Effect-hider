package com.effecthider;

import net.minecraft.client.Minecraft;
import org.joml.Matrix3x2fStack;

import java.lang.reflect.Method;

/**
 * Scales the effect icons toward the top right corner by pushing a matrix on the GUI pose stack.
 * The graphics object is reached by reflection so a rename of the graphics class does not break it.
 */
public final class EffectScaler {
    private static Method poseMethod;
    private static boolean failed;
    private static Matrix3x2fStack pushedOn;

    private EffectScaler() {
    }

    private static Matrix3x2fStack poseOf(Object graphics) {
        if (failed || graphics == null) {
            return null;
        }
        try {
            if (poseMethod == null) {
                poseMethod = graphics.getClass().getMethod("pose");
            }
            return (Matrix3x2fStack) poseMethod.invoke(graphics);
        } catch (ReflectiveOperationException | ClassCastException e) {
            failed = true;
            return null;
        }
    }

    public static void push(Object graphics, int percent) {
        Matrix3x2fStack stack = poseOf(graphics);
        if (stack == null) {
            return;
        }
        float s = EffectHiderConfig.clamp(percent) / 100.0f;
        float width = Minecraft.getInstance().getWindow().getGuiScaledWidth();
        stack.pushMatrix();
        stack.translate(width, 0.0f);
        stack.scale(s, s);
        stack.translate(-width, 0.0f);
        pushedOn = stack;
    }

    public static void pop() {
        if (pushedOn != null) {
            pushedOn.popMatrix();
            pushedOn = null;
        }
    }
}
