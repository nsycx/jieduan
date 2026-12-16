package com.gomoku.model;

/**
 * 对局玩家。每位玩家持有一种棋子颜色。
 */
public final class Player {
    private final String name;
    private final Piece piece;

    public Player(String name, Piece piece) {
        if (piece == null || piece == Piece.EMPTY) {
            throw new IllegalArgumentException("玩家棋子不能为 EMPTY");
        }
        this.name = name;
        this.piece = piece;
    }

    public String name() {
        return name;
    }

    public Piece piece() {
        return piece;
    }
}
