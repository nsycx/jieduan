package com.gomoku.application;

import com.gomoku.model.Position;
import com.gomoku.service.GameService;
import com.gomoku.service.ai.GreedyAiStrategy;
import com.gomoku.service.ai.PatternAiStrategy;
import com.gomoku.util.CoordinateFormatException;
import com.gomoku.util.CoordinateParser;
import com.gomoku.view.ConsoleView;
import com.gomoku.view.InputReader;

/** 程序的主流程：选模式、一局一局地下、下完了问要不要再来。 */
public final class GameController {

    private final ConsoleView view;
    private final InputReader reader;

    public GameController(ConsoleView view, InputReader reader) {
        this.view = view;
        this.reader = reader;
    }

    /** 程序主入口流程。 */
    public void run() {
        view.showWelcome();
        while (true) {
            view.showModeMenu();
            GameSession session = selectSession();
            if (session == null) {
                break;
            }
            boolean exitProgram = false;
            while (true) {
                boolean finished = playOneGame(session);
                if (!finished) {
                    exitProgram = true;
                    break;
                }
                view.showMessage("1) 再来一局（同模式）   2) 返回主菜单   3) 退出程序");
                int choice = reader.readMenuChoice("请选择: ", 1, 3);
                if (choice == 1) {
                    session.restart();
                    continue;
                }
                if (choice == 2) {
                    break;
                }
                exitProgram = true;
                break;
            }
            if (exitProgram) {
                break;
            }
        }
        view.showGoodbye();
    }

    /** 根据菜单选择创建对局会话；返回 null 表示退出程序。 */
    private GameSession selectSession() {
        int mode = reader.readMenuChoice("请选择对战模式: ", 1, 4);
        switch (mode) {
            case 1:
                return GameSession.playerVsPlayer();
            case 2:
                return GameSession.playerVsAi(new GreedyAiStrategy());
            case 3:
                return GameSession.playerVsAi(new PatternAiStrategy());
            default:
                return null;
        }
    }

    /** 下一局棋，直到胜负或平局。返回 false 表示玩家要退出。 */
    private boolean playOneGame(GameSession session) {
        GameService service = session.service();
        while (true) {
            view.showBoard(service);
            if (service.isGameOver()) {
                view.showResult(service);
                return true;
            }
            view.showTurn(service);

            if (session.isAiTurn()) {
                Position aiMove = session.aiDecide();
                session.executeMove(aiMove);
                view.showMessage("AI 落子: " + displayName(aiMove));
                continue;
            }

            String raw = reader.readLine("落子(如 H8) / u 悔棋 / r 重开 / q 退出: ");
            if (raw == null) {
                System.out.println();
                view.showMessage("[提示] 输入流已关闭，程序即将退出。");
                return false;
            }

            String command = raw.toLowerCase();
            if (command.equals("q") || command.equals("quit") || command.equals("exit")) {
                return false;
            }
            if (command.equals("u") || command.equals("undo")) {
                if (session.undoForHuman()) {
                    view.showMessage("已撤销一步，当前轮到 " + service.currentPlayer().name());
                } else {
                    view.showMessage("当前没有可撤销的落子。");
                }
                continue;
            }
            if (command.equals("r") || command.equals("restart")) {
                session.restart();
                view.showMessage("对局已重开，黑棋先行。");
                continue;
            }

            Position move;
            try {
                move = CoordinateParser.parse(raw, service.board().size());
            } catch (CoordinateFormatException e) {
                view.showError(e.getMessage());
                continue;
            }
            if (!service.canPlace(move)) {
                view.showError("该位置已有棋子，请换一个位置。");
                continue;
            }
            session.executeMove(move);
        }
    }

    /** 坐标的展示名（列字母 + 1 基行号，如 H8）。 */
    private String displayName(Position p) {
        return "" + (char) ('A' + p.col()) + (p.row() + 1);
    }
}
