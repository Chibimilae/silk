package net.silkmc.silk.commands.internal;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import net.minecraft.commands.suggestions.SuggestionProviders;

public final class SilkSuggestions {
    private SilkSuggestions() {}

    /** Minecraft 26.4 only accepts custom suggestion code when it is marked as server side. */
    @SuppressWarnings({"unchecked", "rawtypes"})
    public static <S> SuggestionProvider<S> serverOnly(SuggestionProvider<S> provider) {
        return (SuggestionProvider<S>) (SuggestionProvider) SuggestionProviders.serverOnly((SuggestionProvider) provider);
    }
}
