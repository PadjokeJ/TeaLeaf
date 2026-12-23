package dev.padjokej.tealeaf.block.teapot;

import com.mojang.serialization.MapCodec;
import dev.padjokej.tealeaf.TeaLeaf;
import dev.padjokej.tealeaf.entity.ModBlockEntities;
import dev.padjokej.tealeaf.entity.TeapotBlockEntity;
import dev.padjokej.tealeaf.item.ModItems;
import net.minecraft.block.*;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.BlockEntityTicker;
import net.minecraft.block.entity.BlockEntityType;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.DirectionProperty;
import net.minecraft.util.ActionResult;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

public class TeaPotBlock extends BlockWithEntity implements BlockEntityProvider {
    public static final MapCodec<TeaPotBlock> CODEC = createCodec(TeaPotBlock::new);
    public static final DirectionProperty FACING = HorizontalFacingBlock.FACING;

    public static final VoxelShape COLLISION_SHAPE = Block.createCuboidShape(4.0, 1.0, 4.0, 12.0, 6.0, 12.0);

    public static final VoxelShape WEST_SHAPE = Block.createCuboidShape(3.0, 1.0, 3.0, 12.0, 6.0, 12.0);
    public static final VoxelShape EAST_SHAPE = Block.createCuboidShape(4.0, 1.0, 4.0, 13.0, 6.0, 13.0);
    public static final VoxelShape NORTH_SHAPE = Block.createCuboidShape(4.0, 1.0, 3.0, 13.0, 6.0, 12.0);
    public static final VoxelShape SOUTH_SHAPE = Block.createCuboidShape(3.0, 1.0, 4.0, 12.0, 6.0, 13.0);

    public TeaPotBlock(Settings settings) {
        super(settings);
        this.setDefaultState((BlockState) ((BlockState) ((BlockState) this.stateManager.getDefaultState()).with(FACING,
                Direction.NORTH)));
    }

    @Override
    protected MapCodec<? extends BlockWithEntity> getCodec() {
        return CODEC;
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        return ((BlockState) this.getDefaultState()).with(FACING, ctx.getHorizontalPlayerFacing());
    }

    public VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return COLLISION_SHAPE;
    }

    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        switch ((Direction) state.get(FACING)) {
            case SOUTH -> {
                return SOUTH_SHAPE;
            }
            case EAST -> {
                return EAST_SHAPE;
            }
            case WEST -> {
                return WEST_SHAPE;
            }
            default -> {
                return NORTH_SHAPE;
            }
        }
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        return state.with(FACING, rotation.rotate(state.get(FACING)));
    }

    @Override
    public BlockState mirror(BlockState state, BlockMirror mirror) {
        return state.rotate(mirror.getRotation(state.get(FACING)));
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(FACING);
    }

    /* BLOCK ENTITY */
    @Override
    public BlockRenderType getRenderType(BlockState state) {
        return BlockRenderType.MODEL;
    }

    @Override
    protected ActionResult onUse(BlockState state, World world, BlockPos pos, PlayerEntity player, BlockHitResult hit) {
        Hand hand = player.getActiveHand();
        if (!world.isClient) {
            if (world.getBlockEntity(pos) instanceof TeapotBlockEntity teapotBlockEntity) {
                if (player.getStackInHand(hand).getItem() == Items.WATER_BUCKET && teapotBlockEntity.hasWater == 0) {
                    player.setStackInHand(hand,
                            ItemUsage.exchangeStack(player.getStackInHand(hand), player, new ItemStack(Items.BUCKET)));
                    teapotBlockEntity.addWater();

                    world.playSound(null, pos, SoundEvents.ITEM_BUCKET_EMPTY, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    return ActionResult.SUCCESS;
                }
                if (player.getStackInHand(hand).getItem() == Items.BUCKET && teapotBlockEntity.hasWater == 1) {
                    player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                            new ItemStack(Items.WATER_BUCKET)));
                    teapotBlockEntity.removeWater();

                    world.playSound(null, pos, SoundEvents.ITEM_BUCKET_FILL, SoundCategory.BLOCKS, 1.0f, 1.0f);
                    return ActionResult.SUCCESS;
                }
                if (player.getStackInHand(hand).getItem() == ModItems.TEA_CUP && teapotBlockEntity.teaResult > 0) {
                    switch (teapotBlockEntity.teaResult) {
                        case 1:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.ACACIA_TEA)));
                            break;
                        case 2:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.BIRCH_TEA)));
                            break;
                        case 3:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.DARK_OAK_TEA)));
                            break;
                        case 4:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.JUNGLE_TEA)));
                            break;
                        case 5:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.MANGROVE_TEA)));
                            break;
                        case 6:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.OAK_TEA)));
                            break;
                        case 7:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.SPRUCE_TEA)));
                            break;
                        case 9:
                            player.setStackInHand(hand, ItemUsage.exchangeStack(player.getStackInHand(hand), player,
                                    new ItemStack(ModItems.CHERRY_TEA)));
                    }

                    world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL, SoundCategory.BLOCKS, 1.0f, 1.0f);

                    teapotBlockEntity.removeWater();
                    teapotBlockEntity.teaResult = 0;
                    teapotBlockEntity.teaType = 0;
                }
                boolean hasLeafItem;

                hasLeafItem = switch (player.getStackInHand(hand).getItem().toString()) {
                    case "tealeaf:acacia_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(1);
                        yield true;
                    }
                    case "tealeaf:birch_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(2);
                        yield true;
                    }
                    case "tealeaf:dark_oak_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(3);
                        yield true;
                    }
                    case "tealeaf:jungle_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(4);
                        yield true;
                    }
                    case "tealeaf:mangrove_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(5);
                        yield true;
                    }
                    case "tealeaf:oak_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(6);
                        yield true;
                    }
                    case "tealeaf:spruce_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(7);
                        yield true;
                    }
                    case "tealeaf:cherry_tea_leaf" -> {
                        teapotBlockEntity.addTealeaf(9);
                        yield true;
                    }
                    default -> false;
                };
                if (!player.getAbilities().creativeMode && hasLeafItem) {
                    player.getStackInHand(hand).decrement(1);
                }
            }
        }
        return ActionResult.SUCCESS;
    }

    @Nullable
    @Override
    public BlockEntity createBlockEntity(BlockPos pos, BlockState state) {
        return new TeapotBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(World world, BlockState state,
                                                                  BlockEntityType<T> type) {
        return validateTicker(type, ModBlockEntities.TEAPOT, TeapotBlockEntity::tick);
    }

}
