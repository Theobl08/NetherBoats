package net.theobl.netherboats.entity;

import net.minecraft.core.Holder;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.Fluids;
import net.theobl.netherboats.Config;
import java.util.function.Supplier;

public class ModChestBoatEntity extends AbstractChestBoat {

    public ModChestBoatEntity(EntityType<? extends AbstractChestBoat> entityType, Level level, Supplier<Item> dropItem) {
        super(entityType, level, dropItem);
    }

    @Override
    protected double rideHeight(EntityDimensions dimensions) {
        return (double)(dimensions.height() / 3.0F);
    }

    @Override
    public boolean fireImmune() {
        return Config.canNetherBoatUsedOnLava;
    }

    @Override
    public boolean canBoatInFluid(Holder<Fluid> fluid) {
        return super.canBoatInFluid(fluid) ||
                (fluid.value().defaultFluidState().is(Fluids.LAVA) && Config.canNetherBoatUsedOnLava);
    }
}
