package dev.purppecat.marvelprophecies;

import com.mojang.logging.LogUtils;
import dev.purppecat.marvelprophecies.client.MarvelPropheciesClientEvents;
import dev.purppecat.marvelprophecies.config.MarvelPropheciesConfig;
import dev.purppecat.marvelprophecies.data.MarvelPropheciesDataGenerators;
import dev.purppecat.marvelprophecies.power.ability.MarvelPropheciesAbilities;
import dev.purppecat.marvelprophecies.world.entity.MarvelPropheciesEntityTypes;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluidTypes;
import dev.purppecat.marvelprophecies.world.fluid.MarvelPropheciesFluids;
import dev.purppecat.marvelprophecies.world.item.MarvelPropheciesItems;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.threetag.palladium.item.PalladiumCreativeTabs;
import net.threetag.palladium.item.PalladiumItems;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MarvelProphecies.MODID)
public class MarvelProphecies {
    public static final String MODID = "marvelprophecies";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MarvelProphecies(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        registerEventBusses(modEventBus);
        addEventListeners(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, MarvelPropheciesConfig.SPEC);
    }

    private void registerEventBusses(IEventBus modEventBus) {
        MarvelPropheciesAbilities.ABILITIES.register(modEventBus);
        MarvelPropheciesFluids.register(modEventBus);
        MarvelPropheciesFluidTypes.register(modEventBus);
        MarvelPropheciesItems.register(modEventBus);
        MarvelPropheciesEntityTypes.register(modEventBus);
    }

    private void addEventListeners(IEventBus modEventBus) {
        modEventBus.addListener(MarvelPropheciesDataGenerators::onGatherServerData);
        modEventBus.addListener(MarvelPropheciesDataGenerators::onGatherClientData);
        modEventBus.addListener(MarvelPropheciesClientEvents::onRegisterClientExtensions);
        modEventBus.addListener(MarvelPropheciesClientEvents::onRegisterFluidModels);
        modEventBus.addListener(MarvelPropheciesClientEvents::onRegisterRenderers);
    }

    private void commonSetup(FMLCommonSetupEvent event) {}

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == PalladiumCreativeTabs.MAIN.getKey()) {
            event.insertAfter(PalladiumItems.VIAL.asItem().getDefaultInstance(), MarvelPropheciesItems.SUPER_SOLDIER_SERUM_VIAL.toStack(), CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {}
}
