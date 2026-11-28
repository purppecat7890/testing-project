package dev.purppecat.marvelprophecies.data.tag;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItemTags;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import java.util.concurrent.CompletableFuture;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;

public class MarvelPropheciesItemTagProvider extends ItemTagsProvider {
    public MarvelPropheciesItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, MarvelProphecies.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        addShields();
        addUpgrades();
    }

    private void addShields() {
        tag(MarvelPropheciesItemTags.SHIELDS)
                .add(MarvelPropheciesItems.VIBRANIUM_SHIELD.get())
                .add(MarvelPropheciesItems.CAPTAIN_AMERICA_SHIELD.get());
    }

    private void addUpgrades() {
        tag(MarvelPropheciesItemTags.MAGNETIC_RECALL_APPLICABLE)
                .addTag(MarvelPropheciesItemTags.SHIELDS);
    }
}
