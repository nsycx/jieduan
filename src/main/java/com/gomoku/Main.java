package com.gomoku;

import com.gomoku.application.GameController;
import com.gomoku.view.ConsoleView;
import com.gomoku.view.InputReader;

/** 程序入口，把几个对象拼起来然后启动。 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        ConsoleView view = new ConsoleView();
        InputReader reader = new InputReader();
        new GameController(view, reader).run();
    }
}
