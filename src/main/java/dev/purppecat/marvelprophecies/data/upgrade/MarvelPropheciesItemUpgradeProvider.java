package dev.purppecat.marvelprophecies.data.upgrade;

import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItemTags;
import dev.purppecat.marvelprophecies.world.item.upgrade.MarvelPropheciesItemUpgrades;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Item;
import net.threetag.palladium.item.upgrade.ItemUpgrade;

public class MarvelPropheciesItemUpgradeProvider {
    private MarvelPropheciesItemUpgradeProvider() {}

    public static void bootstrap(BootstrapContext<ItemUpgrade> context) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderSet<Item> applicableShields = items.getOrThrow(MarvelPropheciesItemTags.MAGNETIC_RECALL_APPLICABLE);

        ItemUpgrade magneticRecall = new ItemUpgrade(
                applicableShields,
                HolderSet.empty(),
                DataComponentPatch.EMPTY);

        context.register(MarvelPropheciesItemUpgrades.MAGNETIC_RECALL, magneticRecall);
    }
}
