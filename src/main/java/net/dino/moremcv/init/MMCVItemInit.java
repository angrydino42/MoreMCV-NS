package net.dino.moremcv.init;

import net.dino.moremcv.init.MMCVBlockInit;
import net.dino.moremcv.DinoMoreMCV;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class MMCVItemInit {
    public static  BlockItem ASPEN_NS_CHEST_I;
    public static  BlockItem CEDAR_CHEST_I;
    public static  BlockItem COCONUT_CHEST_I;
    public static  BlockItem CYPRESS_CHEST_I;
    public static  BlockItem FIR_NS_CHEST_I;
    public static  BlockItem GHAF_CHEST_I;
    public static  BlockItem JOSHUA_CHEST_I;
    public static  BlockItem LARCH_NS_CHEST_I;
    public static  BlockItem MAHOGANY_CHEST_I;
    public static  BlockItem MAPLE_CHEST_I;
    public static  BlockItem OLIVE_CHEST_I;
    public static  BlockItem PALO_VERDE_CHEST_I;
    public static  BlockItem REDWOOD_CHEST_I;
    public static  BlockItem SAXAUL_CHEST_I;
    public static  BlockItem SUGI_CHEST_I;
    public static  BlockItem WILLOW_CHEST_I;
    public static  BlockItem WISTERIA_CHEST_I;
    public static  BlockItem ASPEN_NS_TRAPPED_CHEST_I;
    public static  BlockItem CEDAR_TRAPPED_CHEST_I;
    public static  BlockItem COCONUT_TRAPPED_CHEST_I;
    public static  BlockItem CYPRESS_TRAPPED_CHEST_I;
    public static  BlockItem FIR_NS_TRAPPED_CHEST_I;
    public static  BlockItem GHAF_TRAPPED_CHEST_I;
    public static  BlockItem JOSHUA_TRAPPED_CHEST_I;
    public static  BlockItem LARCH_NS_TRAPPED_CHEST_I;
    public static  BlockItem MAHOGANY_TRAPPED_CHEST_I;
    public static  BlockItem MAPLE_TRAPPED_CHEST_I;
    public static  BlockItem OLIVE_TRAPPED_CHEST_I;
    public static  BlockItem PALO_VERDE_TRAPPED_CHEST_I;
    public static  BlockItem REDWOOD_TRAPPED_CHEST_I;
    public static  BlockItem SAXAUL_TRAPPED_CHEST_I;
    public static  BlockItem SUGI_TRAPPED_CHEST_I;
    public static  BlockItem WILLOW_TRAPPED_CHEST_I;
    public static  BlockItem WISTERIA_TRAPPED_CHEST_I;
    public MMCVItemInit() {


    }
    private static BlockItem registerItem(String path, Block baseBlock) {
        BlockItem item = new BlockItem(baseBlock, new Item.Settings());
        return Registry.register(
                Registries.ITEM,
                new Identifier(DinoMoreMCV.MOD_ID, path),
                item
        );
    }
    public static void registerItems() {
        ASPEN_NS_CHEST_I = registerItem("aspen_ns_chest", MMCVBlockInit.ASPEN_NS_CHEST);
        CEDAR_CHEST_I = registerItem("cedar_chest", MMCVBlockInit.CEDAR_CHEST);
        COCONUT_CHEST_I = registerItem("coconut_chest", MMCVBlockInit.COCONUT_CHEST);
        CYPRESS_CHEST_I = registerItem("cypress_chest", MMCVBlockInit.CYPRESS_CHEST);
        FIR_NS_CHEST_I = registerItem("fir_ns_chest", MMCVBlockInit.FIR_NS_CHEST);
        GHAF_CHEST_I = registerItem("ghaf_chest", MMCVBlockInit.GHAF_CHEST);
        JOSHUA_CHEST_I = registerItem("joshua_chest", MMCVBlockInit.JOSHUA_CHEST);
        LARCH_NS_CHEST_I = registerItem("larch_ns_chest", MMCVBlockInit.LARCH_NS_CHEST);
        MAHOGANY_CHEST_I = registerItem("mahogany_chest", MMCVBlockInit.MAHOGANY_CHEST);
        MAPLE_CHEST_I = registerItem("maple_chest", MMCVBlockInit.MAPLE_CHEST);
        OLIVE_CHEST_I = registerItem("olive_chest", MMCVBlockInit.OLIVE_CHEST);
        PALO_VERDE_CHEST_I = registerItem("palo_verde_chest", MMCVBlockInit.PALO_VERDE_CHEST);
        REDWOOD_CHEST_I = registerItem("redwood_chest", MMCVBlockInit.REDWOOD_CHEST);
        SAXAUL_CHEST_I = registerItem("saxaul_chest", MMCVBlockInit.SAXAUL_CHEST);
        SUGI_CHEST_I = registerItem("sugi_chest", MMCVBlockInit.SUGI_CHEST);
        WILLOW_CHEST_I = registerItem("willow_chest", MMCVBlockInit.WILLOW_CHEST);
        WISTERIA_CHEST_I = registerItem("wisteria_chest", MMCVBlockInit.WISTERIA_CHEST);

        ASPEN_NS_TRAPPED_CHEST_I = registerItem("aspen_ns_trapped_chest", MMCVBlockInit.ASPEN_NS_TRAPPED_CHEST);
        CEDAR_TRAPPED_CHEST_I = registerItem("cedar_trapped_chest", MMCVBlockInit.CEDAR_TRAPPED_CHEST);
        COCONUT_TRAPPED_CHEST_I = registerItem("coconut_trapped_chest", MMCVBlockInit.COCONUT_TRAPPED_CHEST);
        CYPRESS_TRAPPED_CHEST_I = registerItem("cypress_trapped_chest", MMCVBlockInit.CYPRESS_TRAPPED_CHEST);
        FIR_NS_TRAPPED_CHEST_I = registerItem("fir_ns_trapped_chest", MMCVBlockInit.FIR_NS_TRAPPED_CHEST);
        GHAF_TRAPPED_CHEST_I = registerItem("ghaf_trapped_chest", MMCVBlockInit.GHAF_TRAPPED_CHEST);
        JOSHUA_TRAPPED_CHEST_I = registerItem("joshua_trapped_chest", MMCVBlockInit.JOSHUA_TRAPPED_CHEST);
        LARCH_NS_TRAPPED_CHEST_I = registerItem("larch_ns_trapped_chest", MMCVBlockInit.LARCH_NS_TRAPPED_CHEST);
        MAHOGANY_TRAPPED_CHEST_I = registerItem("mahogany_trapped_chest", MMCVBlockInit.MAHOGANY_TRAPPED_CHEST);
        MAPLE_TRAPPED_CHEST_I = registerItem("maple_trapped_chest", MMCVBlockInit.MAPLE_TRAPPED_CHEST);
        OLIVE_TRAPPED_CHEST_I = registerItem("olive_trapped_chest", MMCVBlockInit.OLIVE_TRAPPED_CHEST);
        PALO_VERDE_TRAPPED_CHEST_I = registerItem("palo_verde_trapped_chest", MMCVBlockInit.PALO_VERDE_TRAPPED_CHEST);
        REDWOOD_TRAPPED_CHEST_I = registerItem("redwood_trapped_chest", MMCVBlockInit.REDWOOD_TRAPPED_CHEST);
        SAXAUL_TRAPPED_CHEST_I = registerItem("saxaul_trapped_chest", MMCVBlockInit.SAXAUL_TRAPPED_CHEST);
        SUGI_TRAPPED_CHEST_I = registerItem("sugi_trapped_chest", MMCVBlockInit.SUGI_TRAPPED_CHEST);
        WILLOW_TRAPPED_CHEST_I = registerItem("willow_trapped_chest", MMCVBlockInit.WILLOW_TRAPPED_CHEST);
        WISTERIA_TRAPPED_CHEST_I = registerItem("wisteria_trapped_chest", MMCVBlockInit.WISTERIA_TRAPPED_CHEST);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.FUNCTIONAL).register(ItemGroup::addItemsToTabGroup);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.REDSTONE).register(ItemGroup::addItemsToTabGroupTwo);
    }
}
