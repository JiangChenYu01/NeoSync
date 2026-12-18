package com.breakinblocks.neosync.client.gui.render;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import org.jetbrains.annotations.Nullable;

/**
 * Bridge for the 26.3 GUI extraction API.
 *
 * <p>26.3 replaced {@code GuiGraphics.submitGuiElementRenderState(...)} with
 * {@code GuiRenderState.addGuiElement(...)}. The render state object itself is
 * unchanged (it still implements {@link GuiElementRenderState}), but the
 * submission entry point moved into a private field of
 * {@link GuiGraphicsExtractor}, so it is reached reflectively here.
 */
public final class GuiElementSubmitter {
    private GuiElementSubmitter() {}

    /** Submits a custom GUI element render state to the current GUI layer. */
    public static void submit(GuiGraphicsExtractor graphics, GuiElementRenderState state) {
        Object renderState = field(graphics, "guiRenderState");
        if (renderState == null) {
            return;
        }
        Method add = method(renderState.getClass(), "addGuiElement", GuiElementRenderState.class);
        if (add == null) {
            return;
        }
        try {
            add.invoke(renderState, state);
        } catch (ReflectiveOperationException | RuntimeException e) {
            // Nothing sensible to do if the internal API changes again.
        }
    }

    /** Returns the currently active scissor rectangle, if any. */
    @Nullable
    public static ScreenRectangle peekScissor(GuiGraphicsExtractor graphics) {
        Object stack = field(graphics, "scissorStack");
        if (stack == null) {
            return null;
        }
        Method peek = method(stack.getClass(), "peek");
        if (peek == null) {
            return null;
        }
        try {
            return (ScreenRectangle) peek.invoke(stack);
        } catch (ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }

    @Nullable
    private static Object field(Object target, String name) {
        try {
            Field f = target.getClass().getDeclaredField(name);
            f.setAccessible(true);
            return f.get(target);
        } catch (ReflectiveOperationException | RuntimeException e) {
            return null;
        }
    }

    @Nullable
    private static Method method(Class<?> owner, String name, Class<?>... params) {
        try {
            return owner.getMethod(name, params);
        } catch (NoSuchMethodException | RuntimeException e) {
            return null;
        }
    }
}
