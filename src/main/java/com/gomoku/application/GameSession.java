package com.gomoku.application;

import com.gomoku.model.Piece;
import com.gomoku.model.Player;
import com.gomoku.model.Position;
import com.gomoku.service.GameService;
import com.gomoku.service.WinChecker;
import com.gomoku.service.ai.AiStrategy;

/**
 * 一次对局会话：聚合对局服务、命令历史与可选的 AI 策略。
 * 双人模式下 AI 策略为 null；人机模式下执白后手。
 *
 * 落子统一经由命令对象执行并入栈，使悔棋天然获得精确回滚能力。
 */
public final class GameSession {

    private final GameService service;
    private final CommandHistory history = new CommandHistory();
    private final AiStrategy aiStrategy;
    private final Piece aiPiece;

    /** 双人对战会话。 */
    public static GameSession playerVsPlayer() {
        return new GameSession(
            new Player("玩家一", Piece.BLACK),
            new Player("玩家二", Piece.WHITE),
            null, null);
    }

    /** 人机对战会话：玩家执黑先行，AI 执白。 */
    public static GameSession playerVsAi(AiStrategy strategy) {
        return new GameSession(
            new Player("你", Piece.BLACK),
            new Player("AI", Piece.WHITE),
            strategy, Piece.WHITE);
    }

    private GameSession(Player black, Player white, AiStrategy aiStrategy, Piece aiPiece) {
        this.service = new GameService(black, white, new WinChecker());
        this.aiStrategy = aiStrategy;
        this.aiPiece = aiPiece;
    }

    public GameService service() {
        return service;
    }

    public boolean isPlayerVsAi() {
        return aiStrategy != null;
    }

    /** 当前是否轮到 AI 行动。 */
    public boolean isAiTurn() {
        return isPlayerVsAi() && !service.isGameOver() && service.currentPiece() == aiPiece;
    }

    /** AI 依据策略决策落子坐标。 */
    public Position aiDecide() {
        return aiStrategy.decide(service.board(), aiPiece);
    }

    /** 执行一次落子（人类或 AI 通用），并入命令历史。 */
    public void executeMove(Position p) {
        Command command = new PlaceStoneCommand(service, p);
        command.execute();
        history.push(command);
    }

    /** 悔棋。人机模式下会连 AI 那一手一起撤，保证轮到玩家。返回是否撤成功。 */
    public boolean undoForHuman() {
        if (history.isEmpty()) {
            return false;
        }
        history.popLast().undo();
        if (isPlayerVsAi() && !history.isEmpty() && service.currentPiece() == aiPiece) {
            history.popLast().undo();
        }
        return true;
    }

    /** 重开本局：清空棋盘与命令历史。 */
    public void restart() {
        service.restart();
        history.clear();
    }
}
