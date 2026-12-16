package com.gomoku.util;

/**
 * 坐标解析失败时抛出的受控异常，携带面向用户的友好提示信息。
 * 由输入层捕获并向玩家展示，绝不允许其作为未处理异常逃逸导致程序崩溃。
 */
public class CoordinateFormatException extends RuntimeException {

    public CoordinateFormatException(String userFriendlyMessage) {
        super(userFriendlyMessage);
    }
}
