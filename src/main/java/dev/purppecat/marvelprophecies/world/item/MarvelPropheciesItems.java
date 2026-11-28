package dev.purppecat.marvelprophecies.world.item;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluids;
import dev.purppecat.marvelprophecies.world.item.upgrade.MarvelPropheciesItemUpgrades;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.threetag.palladium.item.ItemUpgradeTemplateItem;
import net.threetag.palladium.item.VialItem;

public class MarvelPropheciesItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MarvelProphecies.MODID);

    public static final DeferredItem<VialItem> SUPER_SOLDIER_SERUM_VIAL = ITEMS.registerItem("super_soldier_serum_vial", (properties) -> new VialItem(MarvelPropheciesFluids.SUPER_SOLDIER_SERUM.get(), properties.stacksTo(16)));

    public static final DeferredItem<VibraniumThrowingDiscItem> VIBRANIUM_THROWING_DISC = ITEMS.registerItem("vibranium_throwing_disc", VibraniumThrowingDiscItem::new, VibraniumThrowingDiscItem::shieldProperties);

    public static final DeferredItem<VibraniumThrowingPlateItem> VIBRANIUM_THROWING_PLATE = ITEMS.registerItem("vibranium_throwing_plate", VibraniumThrowingPlateItem::new, VibraniumThrowingPlateItem::shieldProperties);

    public static final DeferredItem<VibraniumShieldItem> VIBRANIUM_SHIELD = ITEMS.registerItem("vibranium_shield", VibraniumShieldItem::new, VibraniumShieldItem::shieldProperties);

    public static final DeferredItem<VibraniumShieldItem> CAPTAIN_AMERICA_SHIELD = ITEMS.registerItem("captain_america_shield", VibraniumShieldItem::new, VibraniumShieldItem::shieldProperties);

    public static final DeferredItem<ItemUpgradeTemplateItem> MAGNETIC_RECALL_UPGRADE = ITEMS.registerItem(
            "magnetic_recall_upgrade",
            properties -> new ItemUpgradeTemplateItem(MarvelPropheciesItemUpgrades.MAGNETIC_RECALL, MarvelPropheciesItemTags.MAGNETIC_RECALL_APPLICABLE, properties));

    private MarvelPropheciesItems() {}

    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }
}
