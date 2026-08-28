package net.iamgold3nn.paxium;

import net.iamgold3nn.paxium.compat.CompatManager;
import net.iamgold3nn.paxium.registries.ModCreativeModeTabs;
import net.iamgold3nn.paxium.registries.ModItems;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Mod(Paxium.MOD_ID)
public class Paxium {
    public static final String MOD_ID = "paxium";
    public static final String MOD_NAME = "Paxium";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_NAME);

	public Paxium(IEventBus eventBus) {
		NeoForge.EVENT_BUS.register(this);

		ModCreativeModeTabs.register(eventBus);

		ModItems.register(eventBus);

		CompatManager.init();
	}

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }

    @EventBusSubscriber(modid = MOD_ID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
}
