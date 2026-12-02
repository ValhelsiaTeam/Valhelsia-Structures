package com.stal111.valhelsia_structures.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.contents.TranslatableContents;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.attribute.BedRule;
import net.minecraft.world.attribute.EnvironmentAttribute;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.AbstractBedBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Map;

/**
 * @author Valhelsia Team
 */
public class SleepingBagBlock extends AbstractBedBlock implements SimpleWaterloggedBlock {

    public static final BooleanProperty WATERLOGGED = BlockStateProperties.WATERLOGGED;

    protected static final Map<Direction, VoxelShape> SHAPES = Shapes.rotateHorizontal(Block.box(1.0D, 0.0D, 1.0D, 15.0D, 4.0D, 16.0D));
    protected static final Map<Direction, VoxelShape> FEET_SHAPES = Shapes.rotateHorizontal(Block.box(1.0D, 0.0D, 0.0D, 15.0D, 4.0D, 15.0D));

    public SleepingBagBlock(Properties properties) {
        super(properties);
        this.registerDefaultState(this.stateDefinition.any().setValue(PART, BedPart.FOOT).setValue(OCCUPIED, false).setValue(WATERLOGGED, false));
    }

    @Nonnull
    @Override
    public VoxelShape getShape(@Nonnull BlockState state, @Nonnull BlockGetter level, @Nonnull BlockPos pos, @Nonnull CollisionContext context) {
        return state.getValue(PART) == BedPart.HEAD ? SHAPES.get(state.getValue(FACING)) : FEET_SHAPES.get(state.getValue(FACING));
    }

    @Override
    protected EnvironmentAttribute<BedRule> getBedEnvironmentAttribute() {
        return EnvironmentAttributes.BED_RULE;
    }

    @Override
    public BedRule getBedRule(Level level, BlockPos pos) {
        BedRule base = super.getBedRule(level, pos);
        return new BedRule(base.canSleep(), BedRule.Rule.NEVER, base.destroyOnUse(), base.destroyOnLeave(), base.errorMessage());
    }

    @Override
    protected InteractionResult destroyOnUse(BlockState state, Level level, BlockPos pos, Player player) {
        level.removeBlock(pos, false);

        BlockPos otherPos = pos.relative(state.getValue(FACING).getOpposite());
        if (level.getBlockState(otherPos).is(this)) {
            level.removeBlock(otherPos, false);
        }

        Vec3 boomPos = Vec3.atCenterOf(pos);
        level.explode(null, level.damageSources().badRespawnPointExplosion(boomPos), null, boomPos, 5.0F, true, Level.ExplosionInteraction.BLOCK);

        return InteractionResult.SUCCESS_SERVER;
    }

    @Override
    protected void destroyOnLeave(Level level, BlockPos pos) {
    }

    @Nonnull
    @Override
    public InteractionResult useWithoutItem(@Nonnull BlockState state, @Nonnull Level level, @Nonnull BlockPos pos, @Nonnull Player player, @Nonnull BlockHitResult hit) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS_SERVER;
        }

        BedPart part = state.getValue(PART);
        BlockState otherState = level.getBlockState(pos.relative(getConnectedDirection(state)));
        if (!otherState.is(this) || otherState.getValue(PART) == part) {
            return InteractionResult.CONSUME;
        }

        if (part != BedPart.HEAD) {
            pos = pos.relative(state.getValue(FACING));
            state = level.getBlockState(pos);
        }

        BedRule bedRule = this.getBedRule(level, pos);
        if (bedRule.destroyOnUse()) {
            bedRule.errorMessage().ifPresent(player::sendOverlayMessage);
            return this.destroyOnUse(state, level, pos, player);
        }

        if (state.getValue(OCCUPIED)) {
            if (!kickVillagerOutOfBed(level, pos)) {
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


    public static boolean kickVillagerOutOfBed(Level level, BlockPos pos) {
        List<Villager> list = level.getEntitiesOfClass(Villager.class, new AABB(pos), LivingEntity::isSleeping);

        if (list.isEmpty()) {
            return false;
        }

        list.getFirst().stopSleeping();

        return true;
    }

    @Override
    public void fallOn(Level level, BlockState state, BlockPos pos, Entity entity, double fallDistance) {
        super.fallOn(level, state, pos, entity, fallDistance * 0.7F);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess scheduledTickAccess, BlockPos pos, Direction direction, BlockPos neighborPos, BlockState neighborState, RandomSource random) {
        if (state.getValue(WATERLOGGED)) {
            scheduledTickAccess.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }

        BlockState updated = super.updateShape(state, level, scheduledTickAccess, pos, direction, neighborPos, neighborState, random);
        return updated.isAir() && state.getValue(WATERLOGGED) ? Blocks.WATER.defaultBlockState() : updated;
    }

    @Override
    public @NotNull BlockState playerWillDestroy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nonnull Player player) {
        if (!level.isClientSide() && player.preventsBlockDrops() && state.getValue(PART) == BedPart.FOOT) {
            BlockPos headPos = pos.relative(state.getValue(FACING));
            BlockState headState = level.getBlockState(headPos);

            if (headState.is(this) && headState.getValue(PART) == BedPart.HEAD) {
                level.setBlock(headPos, headState.getValue(WATERLOGGED) ? Blocks.WATER.defaultBlockState() : Blocks.AIR.defaultBlockState(), 35);
                level.levelEvent(player, 2001, headPos, Block.getId(headState));
            }
        }

        return super.playerWillDestroy(level, pos, state, player);
    }

    @Nullable
    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        return state != null ? state.setValue(WATERLOGGED, context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER)) : null;
    }

    @Override
    public void setPlacedBy(@Nonnull Level level, @Nonnull BlockPos pos, @Nonnull BlockState state, @Nullable LivingEntity placer, @Nonnull ItemStack stack) {
        if (!level.isClientSide()) {
            BlockPos facingPos = pos.relative(state.getValue(FACING));

            level.setBlockAndUpdate(facingPos, state.setValue(PART, BedPart.HEAD).setValue(WATERLOGGED, level.getFluidState(facingPos).is(Fluids.WATER)));
            level.updateNeighborsAt(pos, Blocks.AIR);

            state.updateNeighbourShapes(level, pos, 3);
        }
    }

    @Override
    protected void createBlockStateDefinition(@Nonnull StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(WATERLOGGED);
    }

    @Nonnull
    @Override
    public FluidState getFluidState(BlockState state) {
        return state.getValue(WATERLOGGED) ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }
}
