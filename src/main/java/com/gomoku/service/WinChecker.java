package com.gomoku.service;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

/** 判断这一步有没有赢：以落点为原点，四个方向数连子，够五个就是赢。 */
public final class WinChecker {

    /** 连成五子即获胜。 */
    public static final int WIN_COUNT = 5;

    /** 四个轴向：水平、垂直、正斜角（左下-右上）、反斜角（左上-右下）。 */
    private static final int[][] DIRECTIONS = {
        {0, 1},   // 水平：左右
        {1, 0},   // 垂直：上下
        {1, 1},   // 正斜角
        {1, -1}   // 反斜角
    };

    /**
     * 判定在 p 处由 piece 落子后是否形成五连珠。
     * p 必须已在棋盘内且已落有 piece（由调用方保证）。
     */
    public boolean isWinningMove(Board board, Position p, Piece piece) {
        if (piece == Piece.EMPTY || piece == null) {
            return false;
        }
        for (int[] dir : DIRECTIONS) {
            int total = 1
                + countSame(board, p, piece, dir[0], dir[1])
                + countSame(board, p, piece, -dir[0], -dir[1]);
            if (total >= WIN_COUNT) {
                return true;
            }
        }
        return false;
    }

    /** 沿 (dr, dc) 方向统计从 p 出发连续同色棋子数（不含 p 自身）。 */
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
}
