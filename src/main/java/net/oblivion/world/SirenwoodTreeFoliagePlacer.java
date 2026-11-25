package net.oblivion.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.BlobFoliagePlacer;
import net.minecraft.world.gen.foliage.FoliagePlacerType;
import net.oblivion.init.WorldInit;

public class SirenwoodTreeFoliagePlacer extends BlobFoliagePlacer {
    public static final MapCodec<SirenwoodTreeFoliagePlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> createCodec(instance).apply(instance, SirenwoodTreeFoliagePlacer::new));

    private static final int MAX_LEAF_DISTANCE = 6;

    public SirenwoodTreeFoliagePlacer(IntProvider intProvider, IntProvider intProvider2, int i) {
        super(intProvider, intProvider2, i);
    }

    @Override
    protected FoliagePlacerType<?> getType() {
        return WorldInit.SIRENWOOD_TREE_FOLIAGE_PLACER;
    }

    @Override
    protected void generate(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, int trunkHeight, TreeNode treeNode, int foliageHeight, int radius, int offset) {
        BlockPos center = treeNode.getCenter().up(offset);
        int canopyRadius = radius + treeNode.getFoliageRadius();

        this.generateSquare(world, placer, random, config, center, canopyRadius, 0, treeNode.isGiantTrunk());
        this.generateSquare(world, placer, random, config, center, canopyRadius - 1, 1, treeNode.isGiantTrunk());
        this.generateSquare(world, placer, random, config, center, canopyRadius - 2, 2, treeNode.isGiantTrunk());

        for (int x = -canopyRadius; x <= canopyRadius; x++) {
            for (int z = -canopyRadius; z <= canopyRadius; z++) {
                if (this.isPositionInvalid(random, x, 0, z, canopyRadius, false)) {
                    continue;
                }
                boolean outerEdge = this.isPositionInvalid(random, x, 0, z, canopyRadius - 1, false);
                if (random.nextFloat() < (outerEdge ? 0.85F : 0.2F)) {
                    int length = outerEdge ? 1 + random.nextInt(foliageHeight) : 1;
                    this.generateStrand(world, placer, random, config, center, x, z, length);
                }
            }
        }
    }

    private void generateStrand(TestableWorld world, BlockPlacer placer, Random random, TreeFeatureConfig config, BlockPos center, int x, int z, int length) {
        int maxLength = Math.min(length, MAX_LEAF_DISTANCE - Math.abs(x) - Math.abs(z));
        for (int y = 1; y <= maxLength; y++) {
            if (!placeFoliageBlock(world, placer, random, config, center.add(x, -y, z))) {
                return;
            }
        }
    }

    @Override
    protected boolean isInvalidForLeaves(Random random, int dx, int y, int dz, int radius, boolean giantTrunk) {
        return radius < 0 || dx * dx + dz * dz > radius * radius + 1;
    }

}
