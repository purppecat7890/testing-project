package dev.purppecat.marvelprophecies.power.ability;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.threetag.palladium.power.ability.AbilitySerializer;
import net.threetag.palladium.registry.PalladiumRegistryKeys;

public class MarvelPropheciesAbilities {
    public static final DeferredRegister<AbilitySerializer<?>> ABILITIES = DeferredRegister.create(PalladiumRegistryKeys.ABILITY_SERIALIZER, MarvelProphecies.MODID);

    
    public static void init() {}
}
