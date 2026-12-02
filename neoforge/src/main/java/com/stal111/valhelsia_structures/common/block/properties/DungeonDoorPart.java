package com.stal111.valhelsia_structures.common.block.properties;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.StringRepresentable;
import org.jspecify.annotations.NonNull;

/**
 * @author Valhelsia Team
 */
public enum DungeonDoorPart implements StringRepresentable {
    LEFT_1("left_1", Column.LEFT, 0),
    LEFT_2("left_2", Column.LEFT, 1),
    LEFT_3("left_3", Column.LEFT, 2),
    LEFT_4("left_4", Column.LEFT, 3),
    MIDDLE_1("middle_1", Column.MIDDLE, 0),
    MIDDLE_2("middle_2", Column.MIDDLE, 1),
    MIDDLE_3("middle_3", Column.MIDDLE, 2),
    MIDDLE_4("middle_4", Column.MIDDLE, 3),
    RIGHT_1("right_1", Column.RIGHT, 0),
    RIGHT_2("right_2", Column.RIGHT, 1),
    RIGHT_3("right_3", Column.RIGHT, 2),
    RIGHT_4("right_4", Column.RIGHT, 3);

    private static final DungeonDoorPart[] VALUES = values();

    private final String name;
    private final Column column;
    private final int row;

    DungeonDoorPart(String name, Column column, int row) {
        this.name = name;
        this.column = column;
        this.row = row;
    }

    @Override
    public @NonNull String getSerializedName() {
        return this.name;
    }

    public Column getColumn() {
        return this.column;
    }

    public int getRow() {
        return this.row;
    }

    public boolean isBottom() {
        return this.row == 0;
    }

    public boolean isLeft() {
        return this.column == Column.LEFT;
    }

    public boolean isRight() {
        return this.column == Column.RIGHT;
    }

    public boolean isMiddle() {
        return this.column == Column.MIDDLE;
    }

    public static DungeonDoorPart byColumnAndRow(int columnIndex, int row) {
        return VALUES[columnIndex * 4 + row];
    }

    public enum Column {
        LEFT,
        MIDDLE,
        RIGHT;

        public static final Column[] VALUES = values();

        public BlockPos offsetBlockPos(BlockPos pos, Direction direction, boolean opposite) {
            if (this == MIDDLE) {
                return pos;
            }
            boolean clockWise = opposite ? (this == RIGHT) : (this == LEFT);
            return pos.relative(clockWise ? direction.getClockWise() : direction.getCounterClockWise());
        }
    }
}
