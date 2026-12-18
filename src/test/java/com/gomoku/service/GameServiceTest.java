package com.gomoku.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;

import com.gomoku.model.GameState;
import com.gomoku.model.Move;
import com.gomoku.model.Piece;
import com.gomoku.model.Player;
import com.gomoku.model.Position;

public class GameServiceTest {

    private GameService game;

    @Before
    public void setUp() {
        game = new GameService(
            new Player("甲", Piece.BLACK),
            new Player("乙", Piece.WHITE),
            new WinChecker());
    }

    /** 黑棋先行，每次落子后轮流换手。 */
    @Test
    public void playersAlternate() {
        assertEquals(Piece.BLACK, game.currentPiece());
        game.place(new Position(0, 0));
        assertEquals(Piece.WHITE, game.currentPiece());
        game.place(new Position(0, 1));
        assertEquals(Piece.BLACK, game.currentPiece());
    }

    /** 同格不能落两次，canPlace 要挡住。 */
    @Test
    public void cannotPlaceOnOccupiedCell() {
        game.place(new Position(5, 5));
        assertFalse(game.canPlace(new Position(5, 5)));
    }

    /** 五连后进入结束状态，不能再落子。 */
    @Test
    public void winEndsGame() {
        for (int c = 0; c < 4; c++) {
            game.place(new Position(2, c));
            game.place(new Position(10, c));
        }
        game.place(new Position(2, 4));
        assertEquals(GameState.BLACK_WIN, game.state());
        assertTrue(game.isGameOver());
        assertFalse(game.canPlace(new Position(2, 5)));
    }

    /** 悔棋把棋子拿掉、轮次退回，结束的棋局回到进行中。 */
    @Test
    public void undoRollsBackMoveAndTurn() {
        Move first = game.place(new Position(6, 6));
        assertEquals(Piece.WHITE, game.currentPiece());
        game.undo(first);
        assertTrue(game.board().isEmpty(new Position(6, 6)));
        assertEquals(Piece.BLACK, game.currentPiece());
        assertEquals(GameState.PLAYING, game.state());
    }

    /** 重开清空棋盘，黑棋重新先行。 */
    @Test
    public void restartResetsEverything() {
        game.place(new Position(1, 1));
        game.restart();
        assertEquals(0, game.board().occupiedCount());
        assertEquals(Piece.BLACK, game.currentPiece());
        assertEquals(GameState.PLAYING, game.state());
    }
}
