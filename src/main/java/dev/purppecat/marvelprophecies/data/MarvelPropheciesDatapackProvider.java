package dev.purppecat.marvelprophecies.data;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.data.upgrade.MarvelPropheciesItemUpgradeProvider;
import dev.purppecat.marvelprophecies.power.MarvelPropheciesPowers;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class MarvelPropheciesDatapackProvider extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(PalladiumRegistryKeys.POWER, MarvelPropheciesPowers::bootstrap)
            .add(PalladiumRegistryKeys.ITEM_UPGRADE, MarvelPropheciesItemUpgradeProvider::bootstrap);;

    public MarvelPropheciesDatapackProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, BUILDER, Set.of(MarvelProphecies.MODID));
    }
}
