package net.theobl.netherboats.entity;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.theobl.netherboats.NetherBoats;

import java.util.function.Supplier;
import java.util.function.UnaryOperator;

public class ModEntities {
    public static final DeferredRegister.Entities ENTITY_TYPES = DeferredRegister.createEntities(NetherBoats.MODID);

    public static final DeferredHolder<EntityType<?>, EntityType<ModBoatEntity>> CRIMSON_BOAT = ENTITY_TYPES.registerEntityType(
            "crimson_boat",
            boatFactory(NetherBoats.CRIMSON_BOAT),
            MobCategory.MISC,
            boatBuilder()
    );
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoatEntity>> CRIMSON_CHEST_BOAT = ENTITY_TYPES.registerEntityType(
            "crimson_chest_boat",
            chestBoatFactory(NetherBoats.CRIMSON_CHEST_BOAT),
            MobCategory.MISC,
            boatBuilder()
    );
    public static final DeferredHolder<EntityType<?>, EntityType<ModBoatEntity>> WARPED_BOAT = ENTITY_TYPES.registerEntityType(
            "warped_boat",
            boatFactory(NetherBoats.WARPED_BOAT),
            MobCategory.MISC,
            boatBuilder()
    );
    public static final DeferredHolder<EntityType<?>, EntityType<ModChestBoatEntity>> WARPED_CHEST_BOAT = ENTITY_TYPES.registerEntityType(
            "warped_chest_boat",
            chestBoatFactory(NetherBoats.WARPED_CHEST_BOAT),
            MobCategory.MISC,
            boatBuilder()
    );

    private static <E extends Entity> UnaryOperator<EntityType.Builder<E>> boatBuilder() {
        return b -> b.noLootTable()
                .sized(1.375F, 0.5625F)
                .eyeHeight(0.5625F)
                .clientTrackingRange(10);
    }

    private static EntityType.EntityFactory<ModBoatEntity> boatFactory(Supplier<Item> boatItemGetter) {
        return (entityType, level) -> new ModBoatEntity(entityType, level, boatItemGetter);
    }

    private static EntityType.EntityFactory<ModChestBoatEntity> chestBoatFactory(Supplier<Item> boatItemGetter) {
        return (entityType, level) -> new ModChestBoatEntity(entityType, level, boatItemGetter);
    }

    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
