package net.k30.knapriumrewritten.item;

import net.k30.knapriumrewritten.KnapriumRewritten;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.awt.event.InputEvent;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(KnapriumRewritten.MODID);


    public static final DeferredItem<Item> KNAPRIUMESSENCE = ITEMS.register("knapriumessence",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> KNAPRIUMINGOT = ITEMS.register("knapriumingot",
            () -> new Item(new Item.Properties()));



    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);


    }
}
