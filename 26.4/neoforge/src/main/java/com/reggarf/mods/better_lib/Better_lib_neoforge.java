package com.reggarf.mods.better_lib;

import com.reggarf.mods.better_lib.configs.demo.BetterLibConfigScreen;
import com.reggarf.mods.better_lib.gui.screen.BetterConfigScreenHandler;
import com.reggarf.mods.better_lib.popup.manager.WelcomePopupManager;
import com.reggarf.mods.better_lib.popup.network.WelcomePopupPayload;
import com.reggarf.mods.better_lib.villager.VillagerLibRegistry;
import com.reggarf.mods.better_lib.villager.datagen.PoiTypeTagsProvider;
import com.reggarf.mods.better_lib.villager.datagen.TradeSetDataProvider;
import com.reggarf.mods.better_lib.villager.datagen.TradeTagsProvider;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@Mod(Better_lib.MODID)
public class Better_lib_neoforge {

    public Better_lib_neoforge(IEventBus modBus, ModContainer modContainer) {
        Better_lib.LOG.info("Hello NeoForge world!");
        CommonClass.init();

        modBus.addListener(VillagerLibNeoForgeRegistrar::onRegister);
        modBus.addListener(this::gatherRegistries);
        modBus.addListener(GatherDataEvent.Client.class, this::gatherData);
        modBus.addListener(GatherDataEvent.Server.class, this::gatherData);

        modBus.addListener(this::registerPayloads);

        if (FMLEnvironment.getDist().isClient()) {
            modContainer.registerExtensionPoint(
                    IConfigScreenFactory.class,
                    (mc, parent) -> BetterLibConfigScreen.ModScreen(parent)
            );
            modBus.addListener(this::onClientSetup);
        }
    }

    private void gatherRegistries(GatherDataRegistryEntriesEvent event) {
        event.add(Registries.VILLAGER_TRADE, VillagerLibRegistry::bootstrapTrades);
    }

    private void gatherData(GatherDataEvent event) {
        Better_lib.LOG.info("[VillagerLib] gatherData fired!");

        event.addProvider((packOutput, registries) -> new TradeTagsProvider(packOutput, registries));
        event.addProvider((packOutput, registries) -> new PoiTypeTagsProvider(packOutput, registries));
        event.addProvider(TradeSetDataProvider::new);

        Better_lib.LOG.info("[VillagerLib] gatherData: provider added");
    }

    private void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1").optional();
        registrar.playToClient(
                WelcomePopupPayload.TYPE,
                WelcomePopupPayload.STREAM_CODEC,
                (payload, context) -> {
                    if (FMLEnvironment.getDist().isClient()) {
                        context.enqueueWork(() -> {
                            WelcomePopupManager.triggerPopup(payload.delayTicks());
                        });
                    }
                }
        );
    }

    private void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            BetterConfigScreenHandler.register("better_lib", BetterLibConfigScreen::ModScreen);
        });
    }
}
