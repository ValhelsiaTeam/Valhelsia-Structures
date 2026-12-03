package com.stal111.valhelsia_structures.common.block;

import com.stal111.valhelsia_structures.common.block.entity.ExplorersTentBlockEntity;
import com.stal111.valhelsia_structures.common.block.properties.ModBlockStateProperties;
import com.stal111.valhelsia_structures.utils.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.Map;
import java.util.OptionalDouble;

/**
 * Tent Block <br>
 * Valhelsia Structures - com.stal111.valhelsia_structures.common.block.TentBlock
 *
 * @author Valhelsia Team
 * @since 2020-12-10
 */
public class ExplorersTentBlock extends AbstractBedBlock implements SimpleWaterloggedBlock, EntityBlock {

    public static final BooleanProperty SLEEPING_BAG = ModBlockStateProperties.SLEEPING_BAG;

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    protected static final VoxelShape SHAPE = Block.box(0.0D, 0.0D, 0.0D, 16.0D, 16.0D, 16.0D);

    protected static final Map<Direction, VoxelShape> SLEEPING_BAG_SHAPES = Shapes.rotateHorizontal(Block.box(1.0D, 0.0D, 0.0D, 15.0D, 4.0D, 16.0D));

    public ExplorersTentBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.getStateDefinition().any()
                .setValue(FACING, Direction.NORTH)
                .setValue(PART, BedPart.FOOT)
                .setValue(SLEEPING_BAG, false)
                .setValue(OCCUPIED, false)
                .setValue(WATERLOGGED, false));
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(@Nonnull BlockPos pos, @Nonnull BlockState state) {
        return new ExplorersTentBlockEntity(pos, state);
    }

    @Override
    public @NotNull ItemStack getCloneItemStack(@NotNull LevelReader level, @NotNull BlockPos pos, @NotNull BlockState state, boolean includeData, @NotNull Player player) {
        return level.getBlockEntity(pos) instanceof ExplorersTentBlockEntity blockEntity
                ? blockEntity.getAsItem()
                : super.getCloneItemStack(level, pos, state, includeData, player);
    }

    @Nonnull
    @Override
    public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
        return SHAPE;
    }

    @Nonnull
    @Override
    public VoxelShape getCollisionShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
        return state.getValue(SLEEPING_BAG) ? SLEEPING_BAG_SHAPES.get(state.getValue(FACING)) : Shapes.empty();
    }

    @Nonnull
    @Override
    public RenderShape getRenderShape(@Nonnull BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @Override
    protected EnvironmentAttribute<BedRule> getBedEnvironmentAttribute() {
        return EnvironmentAttributes.BED_RULE;
    }

    @Override
    public BedRule getBedRule(Level level, BlockPos pos) {
        BedRule base = super.getBedRule(level, pos);
        return new BedRule(base.canSleep(), BedRule.Rule.NEVER, base.destroyOnUse(), false, base.errorMessage());
    }

    @Override
    public OptionalDouble getSleepHeight(BlockState state, Level level, BlockPos pos) {
        if (!state.is(this) || !state.getValue(SLEEPING_BAG)) {
            return OptionalDouble.empty();
        }
        return OptionalDouble.of(0.25D);
    }

    @Override
    protected InteractionResult destroyOnUse(BlockState state, Level level, BlockPos pos, Player player) {
        level.removeBlock(pos, false);

        Vec3 boomPos = Vec3.atCenterOf(pos);
        level.explode(null, level.damageSources().badRespawnPointExplosion(boomPos), null, boomPos, 5.0F, true, Level.ExplosionInteraction.BLOCK);

        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void destroyOnLeave(Level level, BlockPos pos) {
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        boolean flag = context.getLevel().getFluidState(context.getClickedPos()).getType() == Fluids.WATER;
        return this.defaultBlockState().setValue(FACING, context.getHorizontalDirection().getOpposite()).setValue(WATERLOGGED, flag);
    }

    @Override
    public void setPlacedBy(Level level, BlockPos pos, BlockState state, @Nullable LivingEntity by, ItemStack itemStack) {
        // Tent is a single-block bed; skip AbstractBedBlock's two-part head placement.
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess scheduledTickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (state.getValue(WATERLOGGED)) {
            scheduledTickAccess.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        return state;
    }

    @Override
    protected InteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player, InteractionHand hand, BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof ExplorersTentBlockEntity blockEntity)) {
            return InteractionResult.FAIL;
        }

        if (stack.is(ModTags.Items.SLEEPING_BAGS) && blockEntity.getSleepingBag().isEmpty()) {
            blockEntity.setSleepingBag(stack.copyWithCount(1));

            level.setBlockAndUpdate(pos, state.setValue(SLEEPING_BAG, true));

            if (!player.getAbilities().instabuild) {
                stack.shrink(1);
            }
            return InteractionResult.SUCCESS;
        }

        return super.useItemOn(stack, state, level, pos, player, hand, hitResult);
    }

    @Nonnull
    @Override
    public InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hitResult) {
        if (!(level.getBlockEntity(pos) instanceof ExplorersTentBlockEntity blockEntity)) {
            return InteractionResult.PASS;
        }

        if (!blockEntity.getSleepingBag().isEmpty()) {
            if (level.isClientSide()) {
                return InteractionResult.SUCCESS_SERVER;
            }

            BedRule bedRule = this.getBedRule(level, pos);
            if (bedRule.destroyOnUse()) {
                bedRule.errorMessage().ifPresent(player::sendOverlayMessage);
                return this.destroyOnUse(state, level, pos, player);
            }

            if (state.getValue(OCCUPIED)) {
                if (!SleepingBagBlock.kickVillagerOutOfBed(level, pos)) {
                    player.sendOverlayMessage(Component.translatable("block.valhelsia_structures.sleeping_bag.occupied"));
                }

                return InteractionResult.SUCCESS_SERVER;
            }

            player.startSleepInBed(this, state, bedRule, pos).ifLeft(problem -> {
                if (problem.message() != null) {
                    Component message = problem.message();
                    if (message.getContents() instanceof TranslatableContents contents
                            && contents.getKey().startsWith("block.minecraft.bed.")) {
                        String suffix = contents.getKey().substring("block.minecraft.bed.".length());
                        message = Component.translatable("block.valhelsia_structures.sleeping_bag." + suffix);
                    }
                    player.sendOverlayMessage(message);
                }
            });

            return InteractionResult.SUCCESS_SERVER;
        }

        return InteractionResult.PASS;
    }

    @Nonnull
    @Override
    public BlockState rotate(BlockState state, Rotation rot) {
        return state.setValue(FACING, rot.rotate(state.getValue(FACING)));
    }

    @Nonnull
    @Override
    public BlockState mirror(BlockState state, Mirror mirror) {
        return state.rotate(mirror.getRotation(state.getValue(FACING)));
    }

    @Override
    protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(SLEEPING_BAG, WATERLOGGED);
    }

    @Nonnull
    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
}
