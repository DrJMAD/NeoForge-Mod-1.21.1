package net.drjmad.mod.item;

import net.drjmad.mod.TutorialMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(TutorialMod.MOD_ID);

    public static final DeferredItem<Item> ITANIUM = ITEMS.register("itanium",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> RYZEN = ITEMS.register("ryzen",
            () -> new Item(new Item.Properties()));

    public static final DeferredItem<Item> MIKU_SHARD = ITEMS.register("miku_shard",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}
