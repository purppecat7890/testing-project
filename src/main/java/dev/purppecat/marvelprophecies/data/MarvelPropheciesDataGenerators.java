package dev.purppecat.marvelprophecies.data;

import dev.purppecat.marvelprophecies.data.lang.MarvelPropheciesLanguageProvider;
import dev.purppecat.marvelprophecies.data.model.MarvelPropheciesModelProvider;
import dev.purppecat.marvelprophecies.data.power.MarvelPropheciesDnaPowersProvider;
import dev.purppecat.marvelprophecies.data.recipe.MarvelPropheciesRecipeProvider;
import dev.purppecat.marvelprophecies.data.tag.MarvelPropheciesItemTagProvider;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class MarvelPropheciesDataGenerators {
    public static void onGatherClientData(GatherDataEvent.Client event) {
        event.createProvider(MarvelPropheciesLanguageProvider::new);
        event.createProvider(MarvelPropheciesModelProvider::new);
        registerServerProviders(event);
    }

    public static void onGatherServerData(GatherDataEvent.Server event) {
        registerServerProviders(event);
    }

    private static void registerServerProviders(GatherDataEvent event) {
        event.createProvider(MarvelPropheciesItemTagProvider::new);

        DatapackBuiltinEntriesProvider datapackProvider = event.createProvider(MarvelPropheciesDatapackProvider::new);
        CompletableFuture<HolderLookup.Provider> registryProvider = datapackProvider.getRegistryProvider();

        event.createProvider((out, lookups) -> new MarvelPropheciesDnaPowersProvider(out, registryProvider));
        event.createProvider((out, lookups) -> new MarvelPropheciesRecipeProvider(out, registryProvider));
    }
}
