package net.oblivion.init;

import com.mojang.serialization.MapCodec;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.World;
import net.minecraft.world.gen.feature.DefaultFeatureConfig;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.FeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.foliage.FoliagePlacerType;
import net.minecraft.world.gen.trunk.TrunkPlacerType;
import net.oblivion.OblivionMain;
import net.oblivion.world.*;
import net.oblivion.world.feature.*;

public class WorldInit {

    public static final RegistryKey<World> OBLIVION_WORLD = RegistryKey.of(RegistryKeys.WORLD, OblivionMain.identifierOf("oblivion"));

    public static final FoliagePlacerType<SlimTreeFoliagePlacer> SLIM_TREE_FOLIAGE_PLACER = register("slim_tree_foliage_placer", SlimTreeFoliagePlacer.CODEC);
    public static final FoliagePlacerType<IronTreeFoliagePlacer> IRON_TREE_FOLIAGE_PLACER = register("iron_tree_foliage_placer", IronTreeFoliagePlacer.CODEC);
    public static final FoliagePlacerType<RuneTreeFoliagePlacer> RUNE_TREE_FOLIAGE_PLACER = register("rune_tree_foliage_placer", RuneTreeFoliagePlacer.CODEC);
    public static final FoliagePlacerType<HardwoodTreeFoliagePlacer> HARDWOOD_TREE_FOLIAGE_PLACER = register("hardwood_tree_foliage_placer", HardwoodTreeFoliagePlacer.CODEC);
    public static final FoliagePlacerType<SirenwoodTreeFoliagePlacer> SIRENWOOD_TREE_FOLIAGE_PLACER = register("sirenwood_tree_foliage_placer", SirenwoodTreeFoliagePlacer.CODEC);

    public static final TrunkPlacerType<SirenwoodTrunkPlacer> SIRENWOOD_TRUNK_PLACER = Registry.register(Registries.TRUNK_PLACER_TYPE, OblivionMain.identifierOf("sirenwood_trunk_placer"), new TrunkPlacerType<>(SirenwoodTrunkPlacer.CODEC));

    public static final Feature<OblivionOreFeatureConfig> OBLIVION_ORE = register("oblivion_ore", new OblivionOreFeature(OblivionOreFeatureConfig.CODEC));
    public static final Feature<QuicksandFeatureConfig> QUICKSAND = register("quicksand", new QuicksandFeature(QuicksandFeatureConfig.CODEC));

    public static final Feature<DefaultFeatureConfig> GUIDELIGHT = register("guidelight", new GuidelightFeature(DefaultFeatureConfig.CODEC));

    public static final Feature<DefaultFeatureConfig> OBLIVION_MONSTER_ROOM = register("oblivion_monster_room", new OblivionDungeonFeature(DefaultFeatureConfig.CODEC));

    private static <P extends FoliagePlacer> FoliagePlacerType<P> register(String id, MapCodec<P> codec) {
        return Registry.register(Registries.FOLIAGE_PLACER_TYPE, OblivionMain.identifierOf(id), new FoliagePlacerType<>(codec));
    }

    private static <C extends FeatureConfig, F extends Feature<C>> F register(String name, F feature) {
        return Registry.register(Registries.FEATURE, OblivionMain.identifierOf(name), feature);
    }

    // Todo: Goblin item drop
    public static void init() {
    }
}
