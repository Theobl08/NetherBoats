package net.theobl.netherboats;

import com.mojang.logging.LogUtils;
import net.minecraft.core.dispenser.DispenseBehaviorIds;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.vehicle.boat.AbstractBoat;
import net.minecraft.world.item.*;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.netherboats.entity.*;
import org.slf4j.Logger;

import java.util.function.Supplier;

import static net.minecraft.world.item.CreativeModeTab.TabVisibility.PARENT_AND_SEARCH_TABS;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(NetherBoats.MODID)
public class NetherBoats {
    // Define mod id in a common place for everything to reference
    public static final String MODID = "netherboats";
    // Directly reference a slf4j logger
    private static final Logger LOGGER = LogUtils.getLogger();

    // Create a Deferred Register to hold Items which will all be registered under the "netherboats" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<Item> CRIMSON_BOAT = registerBoat("crimson_boat", ModEntities.CRIMSON_BOAT);
    public static final DeferredItem<Item> CRIMSON_CHEST_BOAT = registerBoat("crimson_chest_boat", ModEntities.CRIMSON_CHEST_BOAT);
    public static final DeferredItem<Item> WARPED_BOAT = registerBoat("warped_boat", ModEntities.WARPED_BOAT);
    public static final DeferredItem<Item> WARPED_CHEST_BOAT = registerBoat("warped_chest_boat", ModEntities.WARPED_CHEST_BOAT);

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public NetherBoats(IEventBus modEventBus, ModContainer modContainer) {
        ModEntities.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);

        ITEMS.register(modEventBus);

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (NetherBoats) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);

        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.LOCAL, Config.SPEC);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("Registering Crimson and Warped boats");
        event.enqueueWork(() -> {});
    }

    // Add the example block item to the building blocks tab
    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
            event.insertAfter(Items.BAMBOO_CHEST_RAFT.getDefaultInstance(), CRIMSON_BOAT.get().getDefaultInstance(), PARENT_AND_SEARCH_TABS);
            event.insertAfter(CRIMSON_BOAT.get().getDefaultInstance(), CRIMSON_CHEST_BOAT.get().getDefaultInstance(), PARENT_AND_SEARCH_TABS);
            event.insertAfter(CRIMSON_CHEST_BOAT.get().getDefaultInstance(), WARPED_BOAT.get().getDefaultInstance(), PARENT_AND_SEARCH_TABS);
            event.insertAfter(WARPED_BOAT.get().getDefaultInstance(), WARPED_CHEST_BOAT.get().getDefaultInstance(), PARENT_AND_SEARCH_TABS);
        }
    }

    @SubscribeEvent
    private void livingIncomingDamage(LivingIncomingDamageEvent event) {
        LivingEntity source = event.getEntity();
        Entity vehicle = source.getVehicle();
        if((vehicle instanceof ModBoatEntity || vehicle instanceof ModChestBoatEntity) && event.getSource() == source.damageSources().lava()) {
            source.clearFire();
            event.setCanceled(true);
        }
    }

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("Welcome to a world with nether boats !");
    }

    private static <T extends AbstractBoat> DeferredItem<Item> registerBoat(String name, Supplier<EntityType<T>> type) {
        return ITEMS.registerItem(
                name,
                BoatItem::new,
                p -> p.cookingFuel(ContextIntProviders.COOKING_TIME_BOATS).stacksTo(1).spawns(type.get()).dispensed(DispenseBehaviorIds.BOAT)
        );
    }
}
