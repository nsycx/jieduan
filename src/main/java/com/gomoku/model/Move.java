package com.gomoku.model;

/**
 * 一次落子记录，用于悔棋与历史追溯。记录坐标、落子方，以及被覆盖前的棋子（便于撤销）。
 */
public final class Move {
    private final Position position;
    private final Piece piece;
    private final Piece previousPiece;

    public Move(Position position, Piece piece, Piece previousPiece) {
        this.position = position;
        this.piece = piece;
        this.previousPiece = previousPiece;
    }

    public Position position() {
        return position;
    }

    public Piece piece() {
        return piece;
    }

    public Piece previousPiece() {
        return previousPiece;
    }
}
