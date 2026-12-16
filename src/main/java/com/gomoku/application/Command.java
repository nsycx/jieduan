package com.gomoku.application;

/**
 * 对局命令接口（命令模式）。每个命令封装一次可撤销的对局操作，
 * 执行与撤销由命令对象自己完成，控制器与历史栈无需了解细节。
 */
public interface Command {

    /** 执行该操作。 */
    void execute();

    /** 撤销该操作，恢复执行前的对局状态。 */
    void undo();
}
