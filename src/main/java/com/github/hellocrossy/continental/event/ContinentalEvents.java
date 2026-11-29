package com.github.hellocrossy.continental.event;

import com.github.hellocrossy.continental.Continental;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.MissingMappingsEvent;

import java.util.List;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ContinentalEvents {

    @SubscribeEvent
    public static void onMissingMappings(MissingMappingsEvent event) {
        List<MissingMappingsEvent.Mapping<Block>> blocksMappingList = event.getMappings(ForgeRegistries.Keys.BLOCKS, Continental.MOD_ID);
        blocksMappingList.forEach(mapping -> {
            String blockPath = mapping.getKey().getPath();
            String namespace = mapping.getKey().getNamespace();
            if (mapping.getKey().getNamespace().contains("wondersoftheworld") || mapping.getKey().getNamespace().contains("ecoregions") || mapping.getKey().getNamespace().contains("exhibitadditions")) {
                switch (blockPath) {
                    //
                }
            }
        });

        List<MissingMappingsEvent.Mapping<Item>> itemsMappingList = event.getMappings(ForgeRegistries.Keys.ITEMS, Continental.MOD_ID);
        itemsMappingList.forEach(mapping -> {
            String itemsPath = mapping.getKey().getPath();
            String namespace = mapping.getKey().getNamespace();
            if (mapping.getKey().getNamespace().contains("wondersoftheworld") || mapping.getKey().getNamespace().contains("ecoregions") || mapping.getKey().getNamespace().contains("exhibitadditions")) {
                switch (itemsPath) {
                    //
                }
            }
        });

        List<MissingMappingsEvent.Mapping<EntityType<?>>> entityMappingList = event.getMappings(ForgeRegistries.Keys.ENTITY_TYPES, Continental.MOD_ID);
        entityMappingList.forEach(mapping -> {
            String entityPath = mapping.getKey().getPath();
            String namespace = mapping.getKey().getNamespace();
            if (mapping.getKey().getNamespace().contains("wondersoftheworld") || mapping.getKey().getNamespace().contains("ecoregions") || mapping.getKey().getNamespace().contains("exhibitadditions")) {
                switch (entityPath) {
                    //
                }
            }
        });
    }
}