package net.silkmc.silk.commands.internal;

import net.minecraft.commands.ParseContext;
import net.silkmc.silk.commands.mixin.CommandBoxAccessor;

import java.util.function.Supplier;

/** Java bridge, because the Kotlin compiler cannot see java.lang.ScopedValue.CallableOp. */
public final class SilkParseContext {

    private SilkParseContext() {
    }

    public static <T> T run(ParseContext context, Supplier<T> action) {
        return CommandBoxAccessor.<T>silkRunWithParseContext(action::get, context);
    }
}
