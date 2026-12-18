package com.gomoku.service;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

public class WinCheckerTest {

    private WinChecker checker;

    @Before
    public void setUp() {
        checker = new WinChecker();
    }

    /** 横向连成五子算赢。 */
    @Test
    public void horizontalFiveWins() {
        Board board = new Board();
        for (int c = 0; c < 4; c++) {
            board.place(new Position(7, c), Piece.BLACK);
        }
        assertTrue(checker.isWinningMove(board, new Position(7, 4), Piece.BLACK));
    }

    /** 竖向连成五子算赢。 */
    @Test
    public void verticalFiveWins() {
        Board board = new Board();
        for (int r = 0; r < 4; r++) {
            board.place(new Position(r, 3), Piece.WHITE);
        }
        assertTrue(checker.isWinningMove(board, new Position(4, 3), Piece.WHITE));
    }

    /** 正斜方向和反斜方向都要能判出来。 */
    @Test
    public void bothDiagonalsWin() {
        Board downRight = new Board();
        for (int i = 0; i < 4; i++) {
            downRight.place(new Position(i, i), Piece.BLACK);
        }
        assertTrue(checker.isWinningMove(downRight, new Position(4, 4), Piece.BLACK));

        Board downLeft = new Board();
        for (int i = 0; i < 4; i++) {
            downLeft.place(new Position(i, 10 - i), Piece.BLACK);
        }
        assertTrue(checker.isWinningMove(downLeft, new Position(4, 6), Piece.BLACK));
    }

    /** 只有四连不算赢。 */
    @Test
    public void fourDoesNotWin() {
        Board four = new Board();
        for (int c = 0; c < 3; c++) {
            four.place(new Position(2, c), Piece.BLACK);
        }
        four.place(new Position(2, 3), Piece.BLACK);
        assertFalse(checker.isWinningMove(four, new Position(2, 3), Piece.BLACK));
    }

    /** 中间有空位时连子被截断，不能跨过去凑五。 */
    @Test
    public void gapBreaksTheLine() {
        Board gap = new Board();
        gap.place(new Position(3, 0), Piece.BLACK);
        gap.place(new Position(3, 1), Piece.BLACK);
        gap.place(new Position(3, 3), Piece.BLACK);
        gap.place(new Position(3, 4), Piece.BLACK);
        gap.place(new Position(3, 5), Piece.BLACK);
        // 从 (3,5) 往左只连到 (3,3)，(3,2) 是空位，不赢
        assertFalse(checker.isWinningMove(gap, new Position(3, 5), Piece.BLACK));
    }

    /** 六个连子同样算赢（边界上超过五）。 */
    @Test
    public void moreThanFiveStillWins() {
        Board board = new Board();
        for (int c = 0; c < 6; c++) {
            board.place(new Position(0, c), Piece.WHITE);
        }
        assertTrue(checker.isWinningMove(board, new Position(0, 3), Piece.WHITE));
    }
}
