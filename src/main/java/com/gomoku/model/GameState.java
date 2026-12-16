package com.gomoku.model;

/**
 * 对局状态。
 */
public enum GameState {
    PLAYING("对局进行中"),
    BLACK_WIN("黑棋获胜"),
    WHITE_WIN("白棋获胜"),
    DRAW("平局");

    private final String description;

    GameState(String description) {
        this.description = description;
    }

    public String description() {
        return description;
    }

    public boolean isOver() {
        return this != PLAYING;
    }
}
