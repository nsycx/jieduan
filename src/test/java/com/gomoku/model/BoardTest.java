package com.gomoku.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import org.junit.Test;

public class BoardTest {

    /** 落子后占用数加一，同一格不能重复落子。 */
    @Test
    public void placeUpdatesOccupancyAndRejectsDuplicate() {
        Board board = new Board();
        Position p = new Position(3, 3);
        board.place(p, Piece.BLACK);
        assertEquals(1, board.occupiedCount());
        assertEquals(Piece.BLACK, board.pieceAt(p));
        try {
            board.place(p, Piece.WHITE);
            fail("同一格应拒绝重复落子");
        } catch (IllegalStateException expected) {
            assertEquals(1, board.occupiedCount());
        }
    }

    /** 撤销落子后恢复为空，占用数减一。 */
    @Test
    public void restoreClearsCell() {
        Board board = new Board();
        Position p = new Position(4, 4);
        board.place(p, Piece.WHITE);
        board.restore(p, Piece.EMPTY);
        assertTrue(board.isEmpty(p));
        assertEquals(0, board.occupiedCount());
    }

    /** 棋盘小于 5 直接拒绝。 */
    @Test
    public void rejectsTooSmallBoard() {
        try {
            new Board(4);
            fail("尺寸小于 5 应抛异常");
        } catch (IllegalArgumentException expected) {
            // 预期行为
        }
    }

    /** 越界坐标访问要抛异常而不是静默出错。 */
    @Test
    public void rejectsOutOfBoundsAccess() {
        Board board = new Board();
        try {
            board.pieceAt(new Position(15, 0));
            fail("越界应抛异常");
        } catch (IllegalArgumentException expected) {
            // 预期行为
        }
    }

    /** 下满后 isFull 为真，clear 后归零。 */
    @Test
    public void fullAndClear() {
        Board board = new Board(5);
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                board.place(new Position(r, c), r % 2 == 0 ? Piece.BLACK : Piece.WHITE);
            }
        }
        assertTrue(board.isFull());
        board.clear();
        assertEquals(0, board.occupiedCount());
        assertFalse(board.isFull());
    }
}
