package com.gomoku.application;

import com.gomoku.model.Move;
import com.gomoku.model.Position;
import com.gomoku.service.GameService;

/**
 * "落子"命令（命令模式的具体命令）。
 * 持有对局服务与目标坐标，execute 时落子并保存落子记录，undo 时依据记录精确回滚。
 */
public final class PlaceStoneCommand implements Command {

    private final GameService service;
    private final Position position;
    private Move executedMove;

    public PlaceStoneCommand(GameService service, Position position) {
        this.service = service;
        this.position = position;
    }

    @Override
    public void execute() {
        executedMove = service.place(position);
    }

    @Override
    public void undo() {
        if (executedMove == null) {
            throw new IllegalStateException("命令尚未执行，无法撤销");
        }
        service.undo(executedMove);
    }
}
