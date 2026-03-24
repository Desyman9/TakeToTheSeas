package me.desy.tttsea.block.custom;

import com.mojang.serialization.MapCodec;
import me.desy.tttsea.item.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.Nullable;

public class FryingPanBlock extends HorizontalDirectionalBlock {

    private static boolean isBatterItem(ItemStack stack) {
        return stack.is(ModItems.PANCAKE_BATTER);
    }
    public static final MapCodec<FryingPanBlock> CODEC = simpleCodec(FryingPanBlock::new);
    private static final VoxelShape SHAPE = Block.box(2.0, 0.0, 2.0, 14.0, 3.0, 14.0);

    public FryingPanBlock(Properties properties) {
        super(properties);
    }

    public static final BooleanProperty HOT = BooleanProperty.create("hot");

    @Override
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block block, BlockPos fromPos, boolean isMoving) {
        boolean isHot=checkBelow(level, pos);
        if (isHot) {
                level.setBlock(pos, state.setValue(HOT, true), 3);
        }else {
            level.setBlock(pos, state.setValue(HOT, false), 3);
        }
        super.neighborChanged(state, level, pos, block, fromPos, isMoving);
    }
    public boolean checkBelow(Level level, BlockPos pos){
            BlockState belowState = level.getBlockState(pos.below());
            return belowState.is(Blocks.CAMPFIRE)
                    || belowState.is(Blocks.SOUL_CAMPFIRE)
                    || belowState.is(Blocks.FIRE)
                    || belowState.is(Blocks.SOUL_FIRE)
                    || belowState.is(Blocks.SMOKER)
                    || belowState.is(Blocks.BLAST_FURNACE)
                    || belowState.is(Blocks.FURNACE)
                    || belowState.is(Blocks.SOUL_FIRE);
    }
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        ItemStack heldItem = player.getItemInHand(InteractionHand.MAIN_HAND);

        if (isBatterItem(heldItem)&&state.getValue(HOT)) {
            if (!player.isCreative()) {
                heldItem.shrink(1);
            }
            level.playSound(player, pos, SoundEvents.GENERIC_EXTINGUISH_FIRE, SoundSource.BLOCKS, 1f, 1f);
            ItemStack dropStack = new ItemStack(ModItems.PANCAKE.get(),1);
            player.getInventory().add(dropStack);
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected MapCodec<? extends HorizontalDirectionalBlock> codec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(HOT, checkBelow(context.getLevel(),context.getClickedPos()));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, HOT);
    }
}