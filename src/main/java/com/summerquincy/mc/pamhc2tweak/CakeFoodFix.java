package com.summerquincy.mc.pamhc2tweak;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

public class CakeFoodFix {
    @SubscribeEvent
    public static void onItemRegister(ModifyDefaultComponentsEvent e) {
        ModList modList = ModList.get();
        if (modList.isLoaded("pamhc2foodextended") && modList.isLoaded("hc2nerf")) {
            Item pavlova = BuiltInRegistries.ITEM.get(ResourceLocation.fromNamespaceAndPath("pamhc2foodextended", "pavlovaitem"));
            e.modify(pavlova, builder -> builder.set(DataComponents.FOOD, new FoodProperties.Builder().nutrition(7).saturationModifier(1.2f).build()));
        }
    }
}
