package me.desy.tttsea.block.custom;

import me.desy.tttsea.block.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.EnumProperty;
import net.minecraft.world.level.block.state.properties.IntegerProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;

public class PillarBlock extends RotatedPillarBlock {
    public enum PillarEnum implements StringRepresentable {
        NONE("none"),
        BOTTOM("bottom"),
        TOP("top"),
        MIDDLE("middle");

        private final String name;

        PillarEnum(String name) {
            this.name = name;
        }

        @Override
        public @NotNull String getSerializedName() {
            return this.name;
        }
    }
    public static final EnumProperty<PillarEnum> CONNECTION = EnumProperty.create("connections",PillarEnum.class);

    public PillarBlock(Properties properties) {
        super(properties);
    }

    protected PillarEnum CheckConnections(Level level, BlockPos blockPos,Direction.Axis axis){
        BlockState topState=level.getBlockState(blockPos.relative(axis,1));
        BlockState bottomState=level.getBlockState(blockPos.relative(axis,-1));

        if (topState.is(this.asBlock())&&bottomState.is(this.asBlock())&&topState.getValue(AXIS).equals(axis)&&bottomState.getValue(AXIS).equals(axis)){
            return PillarEnum.MIDDLE;
        }else if (topState.is(this.asBlock())&&topState.getValue(AXIS).equals(axis)){
            return PillarEnum.BOTTOM;
        }else if (bottomState.is(this.asBlock())&&bottomState.getValue(AXIS).equals(axis)){
            return PillarEnum.TOP;
        }
        return PillarEnum.NONE;
    }

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        level.setBlock(pos, state.setValue(CONNECTION, CheckConnections(level, pos,state.getValue(AXIS))), 2);
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(AXIS, context.getClickedFace().getAxis()).setValue(CONNECTION, CheckConnections(context.getLevel(),context.getClickedPos(),context.getClickedFace().getAxis()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(AXIS, CONNECTION);
    }
}