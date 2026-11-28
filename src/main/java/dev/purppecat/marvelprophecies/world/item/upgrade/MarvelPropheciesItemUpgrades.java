package dev.purppecat.marvelprophecies.world.item.upgrade;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.threetag.palladium.item.upgrade.ItemUpgrade;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class MarvelPropheciesItemUpgrades {
    public static final ResourceKey<ItemUpgrade> MAGNETIC_RECALL = ResourceKey.create(
            PalladiumRegistryKeys.ITEM_UPGRADE,
            Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, "magnetic_recall"));

    private MarvelPropheciesItemUpgrades() {}
}
