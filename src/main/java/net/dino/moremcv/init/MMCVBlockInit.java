package net.dino.moremcv.init;

import net.dino.moremcv.DinoMoreMCV;
import net.dino.moremcv.block.MoreMoreChestBlock;
import net.dino.moremcv.block.MoreMoreTrappedChestBlock;
import net.dino.moremcv.block.entity.MoreMoreChestBlockEntity;
import net.dino.moremcv.block.entity.MoreMoreTrappedChestBlockEntity;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

//class_2378.method_10230 = Registry.register
//class_7923.field_41175 = Registries.BLOCK
//class_7923.field_41181 = Registries.BLOCK_ENTITY_TYPE
//class_2591 = BlockEntityType
//class_2378.method_10226 = registry.Registry
//class_2592.method_20528 = BlockEntityType.Builder.create
//class_2248 = block.Block
//method_11034 = BlockEntityType$Builder
//class_3620 = MapColor

public class MMCVBlockInit {
    public static BlockEntityType<MoreMoreChestBlockEntity> MORE_MORE_CHEST_BLOCK_ENTITY;
    public static BlockEntityType<MoreMoreTrappedChestBlockEntity> MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY;
    public static final List<Block> more_more_chest = new ArrayList<>();
    public static final List<Block> more_more_trapped_chest = new ArrayList<>();

    public static  MoreMoreChestBlock ASPEN_NS_CHEST;
    public static  MoreMoreChestBlock CEDAR_CHEST;
    public static  MoreMoreChestBlock COCONUT_CHEST;
    public static  MoreMoreChestBlock CYPRESS_CHEST;
    public static  MoreMoreChestBlock FIR_NS_CHEST;
    public static  MoreMoreChestBlock GHAF_CHEST;
    public static  MoreMoreChestBlock JOSHUA_CHEST;
    public static  MoreMoreChestBlock LARCH_NS_CHEST;
    public static  MoreMoreChestBlock MAHOGANY_CHEST;
    public static  MoreMoreChestBlock MAPLE_CHEST;
    public static  MoreMoreChestBlock OLIVE_CHEST;
    public static  MoreMoreChestBlock PALO_VERDE_CHEST;
    public static  MoreMoreChestBlock REDWOOD_CHEST;
    public static  MoreMoreChestBlock SAXAUL_CHEST;
    public static  MoreMoreChestBlock SUGI_CHEST;
    public static  MoreMoreChestBlock WILLOW_CHEST;
    public static  MoreMoreChestBlock WISTERIA_CHEST;

    public static  MoreMoreTrappedChestBlock ASPEN_NS_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock CEDAR_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock COCONUT_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock CYPRESS_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock FIR_NS_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock GHAF_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock JOSHUA_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock LARCH_NS_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock MAHOGANY_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock MAPLE_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock OLIVE_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock PALO_VERDE_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock REDWOOD_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock SAXAUL_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock SUGI_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock WILLOW_TRAPPED_CHEST;
    public static  MoreMoreTrappedChestBlock WISTERIA_TRAPPED_CHEST;

    public MMCVBlockInit() {

    }
    private static MoreMoreChestBlock registerBlock(MapColor color, String name) {
        MoreMoreChestBlock chest = new MoreMoreChestBlock(color, name);
        Identifier id = Identifier.of(DinoMoreMCV.MOD_ID, chest.chestType +"_chest");
        Registry.register(Registries.BLOCK, id, chest);
        more_more_chest.add(chest);
        return chest;
    }
    private static MoreMoreTrappedChestBlock registerTrappedBlock(MapColor color, String name) {
        MoreMoreTrappedChestBlock chest = new MoreMoreTrappedChestBlock(color, name);
        Identifier id = Identifier.of(DinoMoreMCV.MOD_ID, chest.chestType + "_trapped_chest");
        Registry.register(Registries.BLOCK, id, chest);
        more_more_trapped_chest.add(chest);
        return chest;

    }
    public static void registerBlocks() {
        ASPEN_NS_CHEST = registerBlock(MapColor.GOLD, "aspen_ns");
        CEDAR_CHEST = registerBlock(MapColor.TERRACOTTA_MAGENTA, "cedar");
        COCONUT_CHEST = registerBlock(MapColor.TERRACOTTA_WHITE, "coconut");
        CYPRESS_CHEST = registerBlock(MapColor.OAK_TAN, "cypress");
        FIR_NS_CHEST = registerBlock(MapColor.TERRACOTTA_LIGHT_GRAY, "fir_ns");
        GHAF_CHEST = registerBlock(MapColor.TERRACOTTA_YELLOW, "ghaf");
        JOSHUA_CHEST = registerBlock(MapColor.GRAY, "joshua");
        LARCH_NS_CHEST = registerBlock(MapColor.TERRACOTTA_CYAN, "larch_ns");
        MAHOGANY_CHEST = registerBlock(MapColor.TERRACOTTA_RED, "mahogany");
        MAPLE_CHEST = registerBlock(MapColor.DIRT_BROWN, "maple");
        OLIVE_CHEST = registerBlock(MapColor.TERRACOTTA_GREEN, "olive");
        PALO_VERDE_CHEST = registerBlock(MapColor.PALE_GREEN, "palo_verde");
        REDWOOD_CHEST = registerBlock(MapColor.DARK_RED, "redwood");
        SAXAUL_CHEST = registerBlock(MapColor.TERRACOTTA_LIGHT_GRAY, "saxaul");
        SUGI_CHEST = registerBlock(MapColor.TERRACOTTA_BROWN, "sugi");
        WILLOW_CHEST = registerBlock(MapColor.TERRACOTTA_GRAY, "willow");
        WISTERIA_CHEST = registerBlock(MapColor.TERRACOTTA_WHITE, "wisteria");

        ASPEN_NS_TRAPPED_CHEST = registerTrappedBlock(MapColor.GOLD, "aspen_ns");
        CEDAR_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_MAGENTA, "cedar");
        COCONUT_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_WHITE, "coconut");
        CYPRESS_TRAPPED_CHEST = registerTrappedBlock(MapColor.OAK_TAN, "cypress");
        FIR_NS_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_LIGHT_GRAY, "fir_ns");
        GHAF_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_YELLOW, "ghaf");
        JOSHUA_TRAPPED_CHEST = registerTrappedBlock(MapColor.GRAY, "joshua");
        LARCH_NS_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_CYAN, "larch_ns");
        MAHOGANY_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_RED, "mahogany");
        MAPLE_TRAPPED_CHEST = registerTrappedBlock(MapColor.DIRT_BROWN, "maple");
        OLIVE_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_GREEN, "olive");
        PALO_VERDE_TRAPPED_CHEST = registerTrappedBlock(MapColor.PALE_GREEN, "palo_verde");
        REDWOOD_TRAPPED_CHEST = registerTrappedBlock(MapColor.DARK_RED, "redwood");
        SAXAUL_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_LIGHT_GRAY, "saxaul");
        SUGI_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_BROWN, "sugi");
        WILLOW_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_GRAY, "willow");
        WISTERIA_TRAPPED_CHEST = registerTrappedBlock(MapColor.TERRACOTTA_WHITE, "wisteria");

        //unlike more chest variants, I register the MapColor and String name at the same time.
        //in MCV, the MapColor and String names are registered separately. I am lazy though
        //and decided to do them at the same time. It also makes less code bloat in general

        MORE_MORE_CHEST_BLOCK_ENTITY = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                Identifier.of(DinoMoreMCV.MOD_ID, "more_more_chest_entity"),
                BlockEntityType.Builder.create(
                        MoreMoreChestBlockEntity::new,
                        more_more_chest.toArray(new Block[0])
                ).build(null)
        );
        MORE_MORE_TRAPPED_CHEST_BLOCK_ENTITY = Registry.register(
                Registries.BLOCK_ENTITY_TYPE,
                Identifier.of(DinoMoreMCV.MOD_ID, "more_more_trapped_chest_entity"),
                BlockEntityType.Builder.create(
                        MoreMoreTrappedChestBlockEntity::new,
                        more_more_trapped_chest.toArray(new Block[0])
                ).build(null)
        );
    }
}
