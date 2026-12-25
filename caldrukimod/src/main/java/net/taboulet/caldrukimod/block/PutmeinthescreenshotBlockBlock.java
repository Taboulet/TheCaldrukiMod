package net.taboulet.caldrukimod.block;

import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.core.Direction;
import net.minecraft.core.BlockPos;

import com.google.common.collect.ImmutableMap;

public class PutmeinthescreenshotBlockBlock extends Block {
	public static final DirectionProperty FACING = HorizontalDirectionalBlock.FACING;
	private final ImmutableMap<BlockState, VoxelShape> shapes = this.makeShapes();

	public PutmeinthescreenshotBlockBlock() {
		super(BlockBehaviour.Properties.of().sound(SoundType.GLASS).strength(1f, 10f).noOcclusion().isRedstoneConductor((bs, br, bp) -> false));
		this.registerDefaultState(this.stateDefinition.any().setValue(FACING, Direction.NORTH));
	}

	private ImmutableMap<BlockState, VoxelShape> makeShapes() {
		return this.getShapeForEachState(state -> {
			return switch (state.getValue(FACING)) {
				case NORTH -> Shapes.or(box(-5, -5, 14, 22, 22, 15), box(-15, -5, 14, -5, 22, 15), box(22, -5, 14, 31, 22, 15), box(31, -6, 13, 32, 23, 15), box(-15, -6, 13, -14, 23, 15), box(-14, -6, 13, 31, -5, 15), box(-14, 22, 13, 31, 23, 15),
						box(-15, -6, 15, 32, 23, 16));
				case EAST -> Shapes.or(box(1, -5, -5, 2, 22, 22), box(1, -5, -15, 2, 22, -5), box(1, -5, 22, 2, 22, 31), box(1, -6, 31, 3, 23, 32), box(1, -6, -15, 3, 23, -14), box(1, -6, -14, 3, -5, 31), box(1, 22, -14, 3, 23, 31),
						box(0, -6, -15, 1, 23, 32));
				case WEST -> Shapes.or(box(14, -5, -6, 15, 22, 21), box(14, -5, 21, 15, 22, 31), box(14, -5, -15, 15, 22, -6), box(13, -6, -16, 15, 23, -15), box(13, -6, 30, 15, 23, 31), box(13, -6, -15, 15, -5, 30), box(13, 22, -15, 15, 23, 30),
						box(15, -6, -16, 16, 23, 31));
				default -> Shapes.or(box(-6, -5, 1, 21, 22, 2), box(21, -5, 1, 31, 22, 2), box(-15, -5, 1, -6, 22, 2), box(-16, -6, 1, -15, 23, 3), box(30, -6, 1, 31, 23, 3), box(-15, -6, 1, 30, -5, 3), box(-15, 22, 1, 30, 23, 3),
						box(-16, -6, 0, 31, 23, 1));
			};
		});
	}

	@Override
	public VoxelShape getShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return shapes.get(state);
	}

	@Override
	public boolean propagatesSkylightDown(BlockState state, BlockGetter reader, BlockPos pos) {
		return true;
	}

	@Override
	public int getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos) {
		return 0;
	}

	@Override
	public VoxelShape getVisualShape(BlockState state, BlockGetter world, BlockPos pos, CollisionContext context) {
		return Shapes.empty();
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		super.createBlockStateDefinition(builder);
		builder.add(FACING);
	}

	@Override
	public BlockState getStateForPlacement(BlockPlaceContext context) {
		BlockState state = super.getStateForPlacement(context);
		if (state == null)
			return null;
		return state.setValue(FACING, context.getHorizontalDirection().getOpposite());
	}

	public BlockState rotate(BlockState state, Rotation rot) {
		return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
	}

	public BlockState mirror(BlockState state, Mirror mirrorIn) {
		return state.rotate(mirrorIn.getRotation(state.getValue(FACING)));
	}
}