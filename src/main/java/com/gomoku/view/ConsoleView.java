package com.gomoku.view;

import com.gomoku.model.GameState;
import com.gomoku.model.Piece;
import com.gomoku.model.Player;
import com.gomoku.service.GameService;

/**
 * 控制台视图。只负责输出展示（欢迎屏、棋盘、回合提示、错误与结算信息），
 * 不做任何输入与业务决策，与 InputReader 保持分离。
 */
public final class ConsoleView {

    private final BoardRenderer boardRenderer = new BoardRenderer();

    public void showWelcome() {
        println("==============================================");
        println("        控制台五子棋 · Gomoku Console");
        println("==============================================");
        println("坐标格式: 列字母+行号 (如 H8)，或 行 列 (如 8 8)");
        println("黑棋 ● 先行，白棋 ○ 后行，五连珠获胜。");
        println();
    }

    /** 对战模式选择菜单。 */
    public void showModeMenu() {
        println();
        println("请选择对战模式:");
        println("  1) 双人对战（同屏轮流执子）");
        println("  2) 人机对战 · 简单（贪心 AI）");
        println("  3) 人机对战 · 困难（棋型识别 AI）");
        println("  4) 退出程序");
    }

    /** 渲染棋盘与当前回合信息。 */
    public void showBoard(GameService service) {
        println();
        println(boardRenderer.render(service.board()));
        println("剩余空位: " + (service.board().size() * service.board().size() - service.board().occupiedCount()));
    }

    public void showTurn(GameService service) {
        Player player = service.currentPlayer();
        println("--> 轮到 " + player.name() + " (" + symbolOf(player.piece()) + ") 落子");
    }

    public void showMessage(String message) {
        println(message);
    }

    /** 输出一个空行，用于段落分隔。 */
    public void showBlankLine() {
        println();
    }

    public void showError(String message) {
        println("  [错误] " + message);
    }

    public void showResult(GameService service) {
        println();
        println(boardRenderer.render(service.board()));
        GameState state = service.state();
        println("**********************************************");
        if (state == GameState.BLACK_WIN || state == GameState.WHITE_WIN) {
            println("  对局结束: " + state.description() + " (" + symbolOf(winnerPiece(state)) + ")");
        } else {
            println("  对局结束: " + state.description());
        }
        println("**********************************************");
    }

    public void showGoodbye() {
        println();
        println("感谢游玩，再见！");
    }

    private Piece winnerPiece(GameState state) {
        return state == GameState.BLACK_WIN ? Piece.BLACK : Piece.WHITE;
    }

    private String symbolOf(Piece piece) {
        return piece == Piece.BLACK ? "●" : "○";
    }

    private void println(String s) {
        System.out.println(s);
    }

    private void println() {
        System.out.println();
    }
}
