package com.breakinblocks.neosync.api.shell;

/** Minimal replacement for the removed {@code net.minecraft.util.Tuple}. */
public record Pair<A, B>(A first, B second) {
    public A getA() {
        return first;
    }

    public B getB() {
        return second;
    }
}
