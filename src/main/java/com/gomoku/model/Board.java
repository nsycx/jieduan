package com.gomoku.model;

/** 棋盘本身，只管格子里的棋子，不管谁赢谁输。 */
public final class Board {
    public static final int DEFAULT_SIZE = 15;

    private final int size;
    private final Piece[][] grid;
    private int occupiedCount;

    public Board() {
        this(DEFAULT_SIZE);
    }

    public Board(int size) {
        if (size < 5) {
            throw new IllegalArgumentException("棋盘尺寸不能小于 5");
        }
        this.size = size;
        this.grid = new Piece[size][size];
        clear();
    }

    public int size() {
        return size;
    }

    /** 清空棋盘，用于重开一局。 */
    public void clear() {
        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {
                grid[r][c] = Piece.EMPTY;
            }
        }
        occupiedCount = 0;
    }

    /** 返回指定坐标的棋子；坐标越界时抛出 IllegalArgumentException。 */
    public Piece pieceAt(Position p) {
        requireWithin(p);
        return grid[p.row()][p.col()];
    }

    public boolean isEmpty(Position p) {
        return pieceAt(p) == Piece.EMPTY;
    }

    /**
     * 在指定坐标落子，返回该位置原先的棋子。
     * 仅当目标为空时才允许落子，否则拒绝——落子合法性由数据模型兜底。
     */
    public Piece place(Position p, Piece piece) {
        requireWithin(p);
        if (piece == null || piece == Piece.EMPTY) {
            throw new IllegalArgumentException("不能落 EMPTY 棋子");
        }
        if (grid[p.row()][p.col()] != Piece.EMPTY) {
            throw new IllegalStateException("该位置已有棋子: " + p);
        }
        Piece previous = grid[p.row()][p.col()];
        grid[p.row()][p.col()] = piece;
        occupiedCount++;
        return previous;
    }

    /**
     * 撤销指定坐标的落子，将其恢复为给定棋子（通常为 EMPTY）。
     * 供悔棋功能使用，不维护历史，仅做状态回滚。
     */
    public void restore(Position p, Piece piece) {
        requireWithin(p);
        if (piece == null) {
            throw new IllegalArgumentException("恢复的棋子不能为 null");
        }
        if (grid[p.row()][p.col()] != Piece.EMPTY && piece != Piece.EMPTY) {
            throw new IllegalStateException("目标位置非空，无法恢复: " + p);
        }
        if (grid[p.row()][p.col()] == Piece.EMPTY && piece == Piece.EMPTY) {
            return;
        }
        grid[p.row()][p.col()] = piece;
        if (piece == Piece.EMPTY) {
            occupiedCount--;
        } else {
            occupiedCount++;
        }
    }

    public boolean isFull() {
        return occupiedCount >= size * size;
    }

    public int occupiedCount() {
        return occupiedCount;
    }

    private void requireWithin(Position p) {
        if (p == null || !p.isWithin(size)) {
            throw new IllegalArgumentException("坐标越界: " + p);
        }
    }
}
