package net.theobl.netherboats;

import net.minecraft.client.model.object.boat.BoatModel;
import net.minecraft.client.renderer.entity.BoatRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;
import net.theobl.netherboats.entity.ModEntities;
import net.theobl.netherboats.entity.ModModelLayers;

@Mod(value = NetherBoats.MODID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = NetherBoats.MODID, value = Dist.CLIENT)
public class NetherBoatsClient {
    public static final DependentDeferredRegister.EntityRenderers ENTITY_RENDERERS = DependentDeferredRegister.createEntityRenderers(NetherBoats.MODID);

    public NetherBoatsClient(IEventBus modEventBus, ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);

        ENTITY_RENDERERS.register(modEventBus);

        ENTITY_RENDERERS.registerRenderer(ModEntities.CRIMSON_BOAT, context -> new BoatRenderer(context, ModModelLayers.CRIMSON_BOAT_LAYER));
        ENTITY_RENDERERS.registerRenderer(ModEntities.CRIMSON_CHEST_BOAT, context -> new BoatRenderer(context, ModModelLayers.CRIMSON_CHEST_BOAT_LAYER));
        ENTITY_RENDERERS.registerRenderer(ModEntities.WARPED_BOAT, context -> new BoatRenderer(context, ModModelLayers.WARPED_BOAT_LAYER));
        ENTITY_RENDERERS.registerRenderer(ModEntities.WARPED_CHEST_BOAT, context -> new BoatRenderer(context, ModModelLayers.WARPED_CHEST_BOAT_LAYER));
    }

    @SubscribeEvent
    private static void registerLayer(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(ModModelLayers.CRIMSON_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.WARPED_BOAT_LAYER, BoatModel::createBoatModel);
        event.registerLayerDefinition(ModModelLayers.CRIMSON_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
        event.registerLayerDefinition(ModModelLayers.WARPED_CHEST_BOAT_LAYER, BoatModel::createChestBoatModel);
    }
}
