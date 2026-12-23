package net.firemuffin303.thaidelight.common.registry;

import net.firemuffin303.thaidelight.ThaiDelight;
import net.firemuffin303.thaidelight.common.world.feature.*;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.random.WeightedList;
import net.minecraft.world.level.block.grower.TreeGrower;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacerType;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

/** Kiểu thân/tán cây riêng + khóa feature. Dữ liệu cây nằm trong data/muffins_thaidelight/worldgen. */
public class ModFeatures {
    public static final TrunkPlacerType<LimeTreeTrunkPlacer> LIME_TRUNK_PLACER = trunk("lime_trunk_placer", new TrunkPlacerType<>(LimeTreeTrunkPlacer.CODEC));
    public static final TrunkPlacerType<DurianTreeTrunkPlacer> DURIAN_TRUNK_PLACER = trunk("durian_trunk_placer", new TrunkPlacerType<>(DurianTreeTrunkPlacer.CODEC));
    public static final TrunkPlacerType<CoconutTreeTrunkPlacer> COCONUT_TRUNK_PLACER = trunk("coconut_trunk_placer", new TrunkPlacerType<>(CoconutTreeTrunkPlacer.CODEC));
    public static final TrunkPlacerType<MegaDurianTrunkPlacer> MEGA_DURIAN_TRUNK_PLACER = trunk("mega_durian_trunk_placer", new TrunkPlacerType<>(MegaDurianTrunkPlacer.CODEC));

    public static final FoliagePlacerType<DurianTreeFoliagePlacer> DURIAN_FOLIAGE_PLACER = foliage("durian_foliage_placer", new FoliagePlacerType<>(DurianTreeFoliagePlacer.CODEC));
    public static final FoliagePlacerType<HangingBlobFoliagePlacer> HANGING_BLOB_FOLIAGE_PLACER = foliage("hanging_blob_foliage_placer", new FoliagePlacerType<>(HangingBlobFoliagePlacer.CODEC));
    public static final FoliagePlacerType<CoconutLeavesFoliagePlacer> COCONUT_FOLIAGE_PLACER = foliage("coconut_foliage_placer", new FoliagePlacerType<>(CoconutLeavesFoliagePlacer.CODEC));
    public static final FoliagePlacerType<PapayaLeavesFoliagePlacer> PAPAYA_FOLIAGE_PLACER = foliage("papaya_foliage_placer", new FoliagePlacerType<>(PapayaLeavesFoliagePlacer.CODEC));

    public static final ResourceKey<Feature> FEATURE_PAPAYA_TREE = feature("papaya_tree");
    public static final ResourceKey<Feature> FEATURE_DURIAN_TREE = feature("durian_tree");
    public static final ResourceKey<Feature> FEATURE_DURAIN_TREE_BEE = feature("durian_tree_bee");
    public static final ResourceKey<Feature> FEATURE_TALL_DURIAN_TREE = feature("tall_durian_tree");
    public static final ResourceKey<Feature> FEATURE_TALL_DURIAN_TREE_BEE = feature("tall_durian_tree_bee");
    public static final ResourceKey<Feature> FEATURE_MANGO_TREE = feature("mango_tree");
    public static final ResourceKey<Feature> FEATURE_MANGO_TREE_BEE = feature("mango_tree_bee");
    public static final ResourceKey<Feature> FEATURE_FANCY_MANGO_TREE = feature("fancy_mango_tree");
    public static final ResourceKey<Feature> FEATURE_FANCY_MANGO_TREE_BEE = feature("fancy_mango_tree_bee");
    public static final ResourceKey<Feature> FEATURE_COCONUT_TREE = feature("coconut_tree");
    public static final ResourceKey<Feature> FEATURE_COCONUT_TREE_BEE = feature("coconut_tree_bee");
    public static final ResourceKey<Feature> FEATURE_LIME_TREE = feature("lime_tree");

    public static final ResourceKey<PlacedFeature> PATCH_LIME_BUSH = placed("patch_lime_bush");
    public static final ResourceKey<PlacedFeature> PATCH_WILD_PEPPER = placed("patch_wild_pepper");
    public static final ResourceKey<PlacedFeature> PATCH_WILD_BASIL = placed("patch_wild_basil");
    public static final ResourceKey<PlacedFeature> PATCH_BUTTERFLY_PEA = placed("patch_butterfly_pea");
    public static final ResourceKey<PlacedFeature> TREES_PAPAYA = placed("trees_papaya");
    public static final ResourceKey<PlacedFeature> TREES_DURIAN = placed("trees_durian");
    public static final ResourceKey<PlacedFeature> TREES_DURIAN_SPARSE_JUNGLE = placed("trees_durian_sparse");
    public static final ResourceKey<PlacedFeature> TREES_MANGO = placed("trees_mango");
    public static final ResourceKey<PlacedFeature> TREES_COCONUT = placed("trees_coconut");

    // Cây mọc từ cây non (người chơi trồng) thấp hơn cây mọc tự nhiên, để đứng dưới đất với tới quả: thân xoài 5–6,
    // sầu riêng 5–6 (2x2: 9–10), dừa 5–7, đu đủ 3–5. Cây tự nhiên giữ nguyên (feature không có tiền tố sapling_).
    public static final ResourceKey<Feature> SAPLING_DURIAN_TREE = feature("sapling_durian_tree");
    public static final ResourceKey<Feature> SAPLING_DURIAN_TREE_BEE = feature("sapling_durian_tree_bee");
    public static final ResourceKey<Feature> SAPLING_TALL_DURIAN_TREE = feature("sapling_tall_durian_tree");
    public static final ResourceKey<Feature> SAPLING_MANGO_TREE = feature("sapling_mango_tree");
    public static final ResourceKey<Feature> SAPLING_MANGO_TREE_BEE = feature("sapling_mango_tree_bee");
    public static final ResourceKey<Feature> SAPLING_COCONUT_TREE = feature("sapling_coconut_tree");
    public static final ResourceKey<Feature> SAPLING_COCONUT_TREE_BEE = feature("sapling_coconut_tree_bee");
    public static final ResourceKey<Feature> SAPLING_PAPAYA_TREE = feature("sapling_papaya_tree");

    // 26.3: (tên, cây thường, cây lớn 2x2, cây khi có hoa gần bên, cây dự phòng) — đúng thứ tự gán trường trong TreeGrower. Sầu riêng 2x2 do DurianSaplingBlock tự xử lý.
    public static final TreeGrower DURIAN = new TreeGrower("muffins_thaidelight:durian", WeightedList.of(SAPLING_DURIAN_TREE),
            WeightedList.of(SAPLING_TALL_DURIAN_TREE), WeightedList.of(SAPLING_DURIAN_TREE_BEE), SAPLING_DURIAN_TREE);
    public static final TreeGrower MANGO = new TreeGrower("muffins_thaidelight:mango",
            WeightedList.of(SAPLING_MANGO_TREE), WeightedList.of(), WeightedList.of(SAPLING_MANGO_TREE_BEE), SAPLING_MANGO_TREE);
    public static final TreeGrower COCONUT = new TreeGrower("muffins_thaidelight:coconut",
            WeightedList.of(SAPLING_COCONUT_TREE), WeightedList.of(), WeightedList.of(SAPLING_COCONUT_TREE_BEE), SAPLING_COCONUT_TREE);
    public static final TreeGrower PAPAYA = new TreeGrower("muffins_thaidelight:papaya",
            WeightedList.of(SAPLING_PAPAYA_TREE), WeightedList.of(), WeightedList.of(SAPLING_PAPAYA_TREE), SAPLING_PAPAYA_TREE);

    private static <P extends net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer> TrunkPlacerType<P> trunk(String id, TrunkPlacerType<P> type) {
        return Registry.register(BuiltInRegistries.TRUNK_PLACER_TYPE, ThaiDelight.modid(id), type);
    }

    private static <P extends net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer> FoliagePlacerType<P> foliage(String id, FoliagePlacerType<P> type) {
        return Registry.register(BuiltInRegistries.FOLIAGE_PLACER_TYPE, ThaiDelight.modid(id), type);
    }

    private static ResourceKey<Feature> feature(String id) {
        return ResourceKey.create(Registries.FEATURE, ThaiDelight.modid(id));
    }

    private static ResourceKey<PlacedFeature> placed(String id) {
        return ResourceKey.create(Registries.PLACED_FEATURE, ThaiDelight.modid(id));
    }

    public static void init() {
    }
}
