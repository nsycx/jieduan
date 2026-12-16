package com.gomoku.service;

import com.gomoku.model.Board;
import com.gomoku.model.GameState;
import com.gomoku.model.Move;
import com.gomoku.model.Piece;
import com.gomoku.model.Player;
import com.gomoku.model.Position;

/** 管一局棋：轮到谁、落子、判胜负、悔棋、重开。界面和输入不归它管。 */
public final class GameService {

    private final Board board;
    private final WinChecker winChecker;
    private final Player blackPlayer;
    private final Player whitePlayer;

    /** 当前轮到哪一方执子。黑棋先行。 */
    private Piece currentPiece = Piece.BLACK;
    private GameState state = GameState.PLAYING;

    public GameService(Player blackPlayer, Player whitePlayer, WinChecker winChecker) {
        this.board = new Board();
        this.blackPlayer = blackPlayer;
        this.whitePlayer = whitePlayer;
        this.winChecker = winChecker;
    }

    public Board board() {
        return board;
    }

    public GameState state() {
        return state;
    }

    /** 返回当前应行动的玩家。 */
    public Player currentPlayer() {
        return currentPiece == Piece.BLACK ? blackPlayer : whitePlayer;
    }

    public Piece currentPiece() {
        return currentPiece;
    }

    public boolean isGameOver() {
        return state.isOver();
    }

    /** 预校验：对局未结束、未满盘、该位置无子时才可落子。 */
    public boolean canPlace(Position p) {
        if (isGameOver() || board.isFull() || !p.isWithin(board.size())) {
            return false;
        }
        return board.isEmpty(p);
    }

    /** 落子并结算，返回这一步的记录，悔棋时要用到。 */
    public Move place(Position p) {
        if (isGameOver()) {
            throw new IllegalStateException("对局已结束，无法继续落子");
        }
        if (!p.isWithin(board.size())) {
            throw new IllegalArgumentException("坐标越界: " + p);
        }
        if (!board.isEmpty(p)) {
            throw new IllegalStateException("该位置已有棋子: " + p);
        }

        Piece previous = board.place(p, currentPiece);
        Move move = new Move(p, currentPiece, previous);

        if (winChecker.isWinningMove(board, p, currentPiece)) {
            state = currentPiece == Piece.BLACK ? GameState.BLACK_WIN : GameState.WHITE_WIN;
        } else if (board.isFull()) {
            state = GameState.DRAW;
        } else {
            currentPiece = currentPiece.opposite();
        }
        return move;
    }

    /** 撤销一步：把棋子拿掉，轮次退回去，结束的棋局也退回进行中。 */
    public void undo(Move move) {
        board.restore(move.position(), move.previousPiece());
        currentPiece = move.piece();
        state = GameState.PLAYING;
    }

    /** 重开一局：清空棋盘，黑棋先行。 */
    public void restart() {
        board.clear();
        currentPiece = Piece.BLACK;
        state = GameState.PLAYING;
    }
}
