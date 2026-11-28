package dev.purppecat.marvelprophecies.data.lang;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.power.MarvelPropheciesPowers;
import dev.purppecat.marvelprophecies.world.entity.MarvelPropheciesEntityTypes;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluidTypes;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItemTags;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import dev.purppecat.marvelprophecies.world.item.upgrade.MarvelPropheciesItemUpgrades;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.neoforged.neoforge.common.data.LanguageProvider;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.threetag.palladium.item.upgrade.ItemUpgrade;

public class MarvelPropheciesLanguageProvider extends LanguageProvider {
    public MarvelPropheciesLanguageProvider(PackOutput output) {
        super(output, MarvelProphecies.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        addPowerTitles();
        addPowerAbilityTitles();
        addPowerAbilityDescriptions();
        addItems();
        addEntityTypes();
        addFluids();
        addTags();
    }

    private void addItems() {
        addItem(MarvelPropheciesItems.SUPER_SOLDIER_SERUM_VIAL, "Super Soldier Serum Vial");
        addItem(MarvelPropheciesItems.VIBRANIUM_SHIELD, "Vibranium Shield");
        addItem(MarvelPropheciesItems.CAPTAIN_AMERICA_SHIELD, "Captain America Shield");
        addItem(MarvelPropheciesItems.MAGNETIC_RECALL_UPGRADE, "Magnetic Recall Upgrade");
        addItem(MarvelPropheciesItems.VIBRANIUM_THROWING_DISC, "Vibranium Throwing Disc");
        addItem(MarvelPropheciesItems.VIBRANIUM_THROWING_PLATE, "Vibranium Throwing Plate");

        addUpgrades();
    }

    private void addTags() {
        add(MarvelPropheciesItemTags.SHIELDS, "Shields");
        add(MarvelPropheciesItemTags.MAGNETIC_RECALL_APPLICABLE, "Magnetic Recall Applicable");
        add(MarvelPropheciesItemTags.UNBREAKABLE, "Unbreakable");
    }

    private void addUpgrades() {
        add(MarvelPropheciesItemUpgrades.MAGNETIC_RECALL, "Magnetic Recall");
    }

    private void addEntityTypes() {
        addEntityType(MarvelPropheciesEntityTypes.THROWING_DISC, "Throwing Disc");
    }

    private void addFluids() {
        add(MarvelPropheciesFluidTypes.SUPER_SOLDIER_SERUM, "Super Soldier Serum");
    }

    private void addPowerTitles() {
        add(MarvelPropheciesPowers.SUPER_SOLDIER_NAME_KEY, "Super Soldier");
    }

    private void addPowerAbilityTitles() {
        add(MarvelPropheciesPowers.SPEED_TITLE_KEY, "Tactical Sprint");
        add(MarvelPropheciesPowers.JUMP_TITLE_KEY, "Combat Leap");
        add(MarvelPropheciesPowers.PHYSIQUE_TITLE_KEY, "Enhanced Physique");
    }

    private void addPowerAbilityDescriptions() {
        add(MarvelPropheciesPowers.SPEED_DESC_KEY, "Boosts movement speed for sustained pursuits and evasion.");
        add(MarvelPropheciesPowers.JUMP_DESC_KEY, "Enhances jump strength to clear obstacles and rooftops.");
        add(MarvelPropheciesPowers.PHYSIQUE_DESC_KEY, "Reinforces natural durability with bonus armor and toughness.");
    }

    protected void add(DeferredHolder<FluidType, ? extends FluidType> fluidType, String name) {
        add(fluidType.get().getDescriptionId(), name);
    }

    protected void add(ResourceKey<ItemUpgrade> upgrade, String name) {
        Identifier id = upgrade.identifier();
        add("palladium.item_upgrade." + id.getNamespace() + "." + id.getPath(), name);
    }
}
