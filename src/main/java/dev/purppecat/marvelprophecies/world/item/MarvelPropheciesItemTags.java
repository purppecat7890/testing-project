package dev.purppecat.marvelprophecies.world.item;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public class MarvelPropheciesItemTags {
    // Shields & Upgrades
    /** Items that function as throwable/blocking shields in Marvel Prophecies. */
    public static final TagKey<Item> SHIELDS = create("shields");
    /** Items that can receive the magnetic recall smithing upgrade. */
    public static final TagKey<Item> MAGNETIC_RECALL_APPLICABLE = create("magnetic_recall_applicable");

    // Common / C-prefixed tags
    /** Items that cannot be broken by normal durability loss. */
    public static final TagKey<Item> UNBREAKABLE = createC("unbreakable");

    private MarvelPropheciesItemTags() {}

    private static TagKey<Item> create(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, name));
    }

    private static TagKey<Item> createC(String name) {
        return TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("c", name));
    }
}
