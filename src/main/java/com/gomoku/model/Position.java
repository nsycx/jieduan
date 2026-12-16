package com.gomoku.model;

import java.util.Objects;

/** 棋盘坐标。内部从 0 开始存，显示时由界面转成 A1 这种写法。 */
public final class Position {
    private final int row;
    private final int col;

    public Position(int row, int col) {
        this.row = row;
        this.col = col;
    }

    public int row() {
        return row;
    }

    public int col() {
        return col;
    }

    /** 判断该坐标是否落在 size×size 棋盘范围内。 */
    public boolean isWithin(int size) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Position)) {
            return false;
        }
        Position other = (Position) o;
        return row == other.row && col == other.col;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, col);
    }

    @Override
    public String toString() {
        return "(" + (row + 1) + ", " + (col + 1) + ")";
    }
}
