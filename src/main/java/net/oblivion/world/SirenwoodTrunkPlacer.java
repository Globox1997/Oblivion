package net.oblivion.world;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.block.BlockState;
import net.minecraft.block.PillarBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.intprovider.IntProvider;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.TestableWorld;
import net.minecraft.world.gen.feature.TreeFeatureConfig;
import net.minecraft.world.gen.foliage.FoliagePlacer;
import net.minecraft.world.gen.trunk.TrunkPlacer;
import net.minecraft.world.gen.trunk.TrunkPlacerType;
import net.oblivion.init.WorldInit;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

public class SirenwoodTrunkPlacer extends TrunkPlacer {

    public static final MapCodec<SirenwoodTrunkPlacer> CODEC = RecordCodecBuilder.mapCodec(instance -> fillTrunkPlacerFields(instance).and(instance.group(
            IntProvider.createValidatingCodec(1, 8).fieldOf("branch_count").forGetter(placer -> placer.branchCount),
            IntProvider.createValidatingCodec(1, 6).fieldOf("branch_length").forGetter(placer -> placer.branchLength)
    )).apply(instance, SirenwoodTrunkPlacer::new));

    private final IntProvider branchCount;
    private final IntProvider branchLength;

    public SirenwoodTrunkPlacer(int baseHeight, int firstRandomHeight, int secondRandomHeight, IntProvider branchCount, IntProvider branchLength) {
        super(baseHeight, firstRandomHeight, secondRandomHeight);
        this.branchCount = branchCount;
        this.branchLength = branchLength;
    }

    @Override
    protected TrunkPlacerType<?> getType() {
        return WorldInit.SIRENWOOD_TRUNK_PLACER;
    }

    @Override
    public List<FoliagePlacer.TreeNode> generate(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, int height, BlockPos startPos, TreeFeatureConfig config) {
        setToDirt(world, replacer, random, startPos.down(), config);
        for (int i = 0; i < height; i++) {
            this.getAndSetState(world, replacer, random, startPos.up(i), config);
        }
        for (Direction direction : Direction.Type.HORIZONTAL) {
            BlockPos rootPos = startPos.offset(direction);
            if (random.nextInt(3) != 0 && !this.canReplace(world, rootPos.down())) {
                this.getAndSetState(world, replacer, random, rootPos, config);
            }
        }

        List<FoliagePlacer.TreeNode> nodes = new ArrayList<>();
        nodes.add(new FoliagePlacer.TreeNode(startPos.up(height - 1), 1, false));

        int branches = this.branchCount.get(random);
        float startAngle = random.nextFloat() * MathHelper.TAU;
        for (int i = 0; i < branches; i++) {
            float angle = startAngle + MathHelper.TAU * i / branches + (random.nextFloat() - 0.5F) * 0.5F;
            int branchStart = Math.max(1, height - 2 - random.nextInt(3));
            nodes.add(this.generateBranch(world, replacer, random, startPos.up(branchStart), angle, this.branchLength.get(random), config));
        }
        return nodes;
    }

    private FoliagePlacer.TreeNode generateBranch(TestableWorld world, BiConsumer<BlockPos, BlockState> replacer, Random random, BlockPos branchStart, float angle, int length, TreeFeatureConfig config) {
        float cos = MathHelper.cos(angle);
        float sin = MathHelper.sin(angle);
        Direction.Axis axis = Math.abs(cos) > Math.abs(sin) ? Direction.Axis.X : Direction.Axis.Z;
        BlockPos pos = branchStart;
        for (int step = 1; step <= length; step++) {
            int rise = step > 1 && step < length ? 1 : 0;
            pos = branchStart.add(Math.round(cos * step), rise, Math.round(sin * step));
            this.getAndSetState(world, replacer, random, pos, config, state -> state.withIfExists(PillarBlock.AXIS, axis));
        }
        return new FoliagePlacer.TreeNode(pos, 0, false);
    }
}
