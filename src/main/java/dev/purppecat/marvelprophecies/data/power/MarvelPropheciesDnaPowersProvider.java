package dev.purppecat.marvelprophecies.data.power;

import dev.purppecat.marvelprophecies.MarvelProphecies;
import dev.purppecat.marvelprophecies.power.MarvelPropheciesPowers;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import net.argon.mod.dna.DnaPowers;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.data.JsonCodecProvider;

public class MarvelPropheciesDnaPowersProvider extends JsonCodecProvider<DnaPowers.Entry> {
    public MarvelPropheciesDnaPowersProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(
                output,
                PackOutput.Target.DATA_PACK,
                "dna_transfer/powers",
                DnaPowers.Entry.CODEC,
                lookupProvider,
                MarvelProphecies.MODID);
    }

    @Override
    protected void gather() {
        Identifier superSoldierId = MarvelPropheciesPowers.SUPER_SOLDIER.identifier();
        unconditional(
                superSoldierId,
                new DnaPowers.Entry(
                        Optional.of(superSoldierId),
                        Optional.empty(),
                        true, true, true, true, true, true,
                        Optional.empty(),
                        Optional.of(List.of(0x3BF2C4, 0x3BF2C4)),
                        Optional.empty(),
                        List.of(),
                        List.of(),
                        Optional.empty(),
                        Optional.empty(),
                        Optional.empty()));
    }
}
