package net.k30.knapriumrewritten.item;

import net.k30.knapriumrewritten.KnapriumRewritten;
import net.k30.knapriumrewritten.block.ModBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TAB =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, KnapriumRewritten.MODID);

    public static final Supplier<CreativeModeTab> KNAPRIUM_REWRITTEN_TAB = CREATIVE_MODE_TAB.register("knaprium_rewritten_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.KNAPRIUMESSENCE.get()))
                    .title(Component.translatable("Knaprium Rewritten"))
                    .displayItems((itemDisplayParameters, output) -> {

                        output.accept(ModItems.KNAPRIUMESSENCE);
                        output.accept(ModItems.KNAPRIUMINGOT);
                        output.accept(ModBlocks.KNAPRIUM_BLOCK);
                        output.accept(ModBlocks.REFINING_CRYSTAL_ORE);

                    })




                    .build());




    public static void register(IEventBus eventbus) {
        CREATIVE_MODE_TAB.register(eventbus);
    }
}
