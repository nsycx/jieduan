package com.gomoku.application;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * 命令历史栈。以栈结构保存本局已执行的对局命令，支撑单步悔棋。
 * 重开一局时清空，与对局生命周期保持一致。
 */
public final class CommandHistory {

    private final Deque<Command> history = new ArrayDeque<>();

    public void push(Command command) {
        history.push(command);
    }

    /** 弹出最近一条命令；历史为空时返回 null。 */
    public Command popLast() {
        return history.isEmpty() ? null : history.pop();
    }

    public boolean isEmpty() {
        return history.isEmpty();
    }

    public void clear() {
        history.clear();
    }
}
