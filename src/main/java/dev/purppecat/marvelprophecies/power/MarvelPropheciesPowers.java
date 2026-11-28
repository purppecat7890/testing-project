package dev.purppecat.marvelprophecies.power;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.attributes.AttributeModifier.Operation;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Items;
import net.threetag.palladium.icon.ItemIcon;
import net.threetag.palladium.logic.value.holder.DoubleValueHolder;
import net.threetag.palladium.logic.value.holder.TextComponentValueHolder;
import net.threetag.palladium.power.Power;
import net.threetag.palladium.power.ability.AbilityDescription;
import net.threetag.palladium.power.ability.AbilityProperties;
import net.threetag.palladium.power.ability.AbilityStateManager;
import net.threetag.palladium.power.ability.AttributeModifierAbility;
import net.threetag.palladium.power.ability.AttributeModifierAbility.DynamicModifier;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public final class MarvelPropheciesPowers {
    public static final ResourceKey<Power> SUPER_SOLDIER = create("super_soldier");

    public static final String SUPER_SOLDIER_NAME_KEY = "power." + MarvelProphecies.MODID + ".super_soldier";
    public static final String SPEED_TITLE_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.speed";
    public static final String SPEED_DESC_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.speed.description";
    public static final String JUMP_TITLE_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.jump_boost";
    public static final String JUMP_DESC_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.jump_boost.description";
    public static final String PHYSIQUE_TITLE_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.physique";
    public static final String PHYSIQUE_DESC_KEY = "ability." + MarvelProphecies.MODID + ".super_soldier.physique.description";

    private MarvelPropheciesPowers() {}

    private static ResourceKey<Power> create(String name) {
        return ResourceKey.create(
                PalladiumRegistryKeys.POWER,
                Identifier.fromNamespaceAndPath(MarvelProphecies.MODID, name));
    }

    public static void bootstrap(BootstrapContext<Power> context) {
        context.register(SUPER_SOLDIER, new Power(
                null,
                new TextComponentValueHolder(Component.translatable(SUPER_SOLDIER_NAME_KEY)),
                new ItemIcon(MarvelPropheciesItems.SUPER_SOLDIER_SERUM_VIAL),
                false,
                false,
                Map.of(
                        "speed", new AttributeModifierAbility(
                                List.of(new DynamicModifier(
                                        Attributes.MOVEMENT_SPEED,
                                        Optional.empty(),
                                        new DoubleValueHolder(0.55D),
                                        Operation.ADD_MULTIPLIED_TOTAL)),
                                AbilityProperties.BASIC
                                        .title(new TextComponentValueHolder(Component.translatable(SPEED_TITLE_KEY)))
                                        .description(new AbilityDescription(new TextComponentValueHolder(Component.translatable(SPEED_DESC_KEY))))
                                        .icon(new ItemIcon(Items.SUGAR)),
                                AbilityStateManager.EMPTY,
                                Collections.emptyList()),
                        "jump_boost", new AttributeModifierAbility(
                                List.of(new DynamicModifier(
                                        Attributes.JUMP_STRENGTH,
                                        Optional.empty(),
                                        new DoubleValueHolder(0.45D),
                                        Operation.ADD_MULTIPLIED_TOTAL)),
                                AbilityProperties.BASIC
                                        .title(new TextComponentValueHolder(Component.translatable(JUMP_TITLE_KEY)))
                                        .description(new AbilityDescription(new TextComponentValueHolder(Component.translatable(JUMP_DESC_KEY))))
                                        .icon(new ItemIcon(Items.RABBIT_FOOT)),
                                AbilityStateManager.EMPTY,
                                Collections.emptyList()),
                        "physique", new AttributeModifierAbility(
                                List.of(
                                        new DynamicModifier(
                                                Attributes.ARMOR,
                                                Optional.empty(),
                                                new DoubleValueHolder(8.0D),
                                                Operation.ADD_VALUE),
                                        new DynamicModifier(
                                                Attributes.ARMOR_TOUGHNESS,
                                                Optional.empty(),
                                                new DoubleValueHolder(4.0D),
                                                Operation.ADD_VALUE)),
                                AbilityProperties.BASIC
                                        .title(new TextComponentValueHolder(Component.translatable(PHYSIQUE_TITLE_KEY)))
                                        .description(new AbilityDescription(new TextComponentValueHolder(Component.translatable(PHYSIQUE_DESC_KEY))))
                                        .icon(new ItemIcon(Items.IRON_CHESTPLATE)),
                                AbilityStateManager.EMPTY,
                                Collections.emptyList())),
                Collections.emptyMap()));
    }
}
