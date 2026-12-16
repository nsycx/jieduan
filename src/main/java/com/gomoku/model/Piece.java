package com.gomoku.model;

/**
 * 棋子类型。EMPTY 表示空位，其余为对局双方的棋子。
 */
public enum Piece {
    EMPTY('+'),
    BLACK('●'),
    WHITE('○');

    private final char symbol;

    Piece(char symbol) {
        this.symbol = symbol;
    }

    /** 返回该棋子在棋盘上的显示符号。 */
    public char symbol() {
        return symbol;
    }

    /** 返回对方棋子；EMPTY 无对方概念，返回自身。 */
    public Piece opposite() {
        switch (this) {
            case BLACK:
                return WHITE;
            case WHITE:
                return BLACK;
            default:
                return EMPTY;
        }
    }

    public boolean isOccupied() {
        return this != EMPTY;
    }
}
