package dev.purppecat.marvelprophecies;

import dev.purppecat.marvelprophecies.config.MarvelPropheciesConfig;
import dev.purppecat.marvelprophecies.power.ability.MarvelPropheciesAbilities;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(MarvelProphecies.MODID)
public class MarvelProphecies {
    public static final String MODID = "marvelprophecies";
    public static final Logger LOGGER = LogUtils.getLogger();

    public MarvelProphecies(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        NeoForge.EVENT_BUS.register(this);

        modEventBus.addListener(this::addCreative);

        initializeSetup();
        bussesSetup(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, MarvelPropheciesConfig.SPEC);
    }

    private void bussesSetup(IEventBus modEventBus) {
        MarvelPropheciesAbilities.ABILITIES.register(modEventBus);
    }

    private void initializeSetup() {
        MarvelPropheciesAbilities.init();
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
}
