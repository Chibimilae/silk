package net.silkmc.silk.commands.internal;

import java.util.function.Predicate;

/**
 * Marks a command requirement created through Silk. Minecraft 26.4 rejects arbitrary
 * predicates, so {@code MixinCommandBox} lets exactly these through.
 */
public record SilkRequirement<T>(Predicate<T> predicate) implements Predicate<T> {
    @Override
    public boolean test(T source) {
        return predicate.test(source);
    }
}
