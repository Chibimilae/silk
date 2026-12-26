package net.silkmc.silk.commands.internal;

import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import net.minecraft.commands.suggestions.ServerOnlyCustomSuggestion;
import net.minecraft.commands.suggestions.SuggestionContext;
import net.minecraft.server.MinecraftServer;

import java.util.concurrent.CompletableFuture;

public final class SilkSuggestions {
    private SilkSuggestions() {}

    /**
     * Minecraft 26.4 only accepts custom suggestion code on server commands when it is a
     * {@link net.minecraft.commands.suggestions.CustomSuggestion}. Client commands use the same
     * wrapper, so the two-argument method must not require a server.
     */
    public static <S> SuggestionProvider<S> serverOnly(SuggestionProvider<S> provider) {
        return new Wrapper<>(provider).toBrigadier();
    }

    private record Wrapper<S>(SuggestionProvider<S> provider) implements ServerOnlyCustomSuggestion {

        @Override
        @SuppressWarnings("unchecked")
        public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context,
                                                       SuggestionsBuilder builder) throws CommandSyntaxException {
            return provider.getSuggestions((CommandContext<S>) context, builder);
        }

        @Override
        public CompletableFuture<Suggestions> generate(MinecraftServer server,
                                                       CommandContext<? extends SuggestionContext> context,
                                                       SuggestionsBuilder builder) throws CommandSyntaxException {
            return generate(context, builder);
        }
    }
}
