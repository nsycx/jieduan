package com.gomoku.service.ai;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

/** 简单 AI：挨个空位算连子数，哪分高下哪。不会做棋型，纯粹贪心。 */
public final class GreedyAiStrategy implements AiStrategy {

    private static final int[][] DIRECTIONS = {
        {0, 1}, {1, 0}, {1, 1}, {1, -1}
    };

    @Override
    public Position decide(Board board, Piece aiPiece) {
        if (board.occupiedCount() == 0) {
            return centerOf(board);
        }
        Position best = null;
        int bestScore = Integer.MIN_VALUE;
        for (Position p : emptyCells(board)) {
            int attack = lineScore(board, p, aiPiece);
            int defend = lineScore(board, p, aiPiece.opposite());
            int score = attack + defend;
            if (score > bestScore) {
                bestScore = score;
                best = p;
            }
        }
        return best != null ? best : firstEmpty(board);
    }

    @Override
    public String name() {
        return "简单贪心";
    }

    /** 单点四方向连子数平方和。 */
    private int lineScore(Board board, Position p, Piece piece) {
        int total = 0;
        for (int[] dir : DIRECTIONS) {
            int count = 1
                + countSame(board, p, piece, dir[0], dir[1])
                + countSame(board, p, piece, -dir[0], -dir[1]);
            total += count * count;
        }
        return total;
    }

    private int countSame(Board board, Position p, Piece piece, int dr, int dc) {
        int count = 0;
        int r = p.row() + dr;
        int c = p.col() + dc;
        while (r >= 0 && r < board.size() && c >= 0 && c < board.size()
               && board.pieceAt(new Position(r, c)) == piece) {
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }

    private Position centerOf(Board board) {
        int mid = board.size() / 2;
        return new Position(mid, mid);
    }

    private Position firstEmpty(Board board) {
        for (int r = 0; r < board.size(); r++) {
            for (int c = 0; c < board.size(); c++) {
                Position p = new Position(r, c);
                if (board.isEmpty(p)) {
                    return p;
                }
            }
        }
        throw new IllegalStateException("棋盘已满，无子可下");
    }

    private Iterable<Position> emptyCells(Board board) {
        java.util.List<Position> cells = new java.util.ArrayList<>();
        for (int r = 0; r < board.size(); r++) {
            for (int c = 0; c < board.size(); c++) {
                Position p = new Position(r, c);
                if (board.isEmpty(p)) {
                    cells.add(p);
                }
            }
        }
        return cells;
    }
}
