package com.gomoku.util;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.gomoku.model.Position;

/** 把玩家输入的 H8、a 12、8 8 这类文本转成棋盘坐标。格式不对就抛异常提示。 */
public final class CoordinateParser {

    private static final Pattern LETTER_FIRST = Pattern.compile("^([A-Za-z])\\s*(\\d{1,2})$");
    private static final Pattern NUMBER_PAIR = Pattern.compile("^(\\d{1,2})\\s+(\\d{1,2})$");

    private CoordinateParser() {
    }

    /** 把原始输入解析为 0 基坐标；失败抛 CoordinateFormatException。 */
    public static Position parse(String raw, int boardSize) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new CoordinateFormatException("输入为空，请输入坐标（示例: H8 或 8 8）");
        }
        String s = raw.trim();

        Matcher letterFirst = LETTER_FIRST.matcher(s);
        if (letterFirst.matches()) {
            int col = Character.toUpperCase(letterFirst.group(1).charAt(0)) - 'A';
            int row = Integer.parseInt(letterFirst.group(2));
            return checked(row, col, boardSize);
        }

        Matcher numberPair = NUMBER_PAIR.matcher(s);
        if (numberPair.matches()) {
            int row = Integer.parseInt(numberPair.group(1));
            int col = Integer.parseInt(numberPair.group(2)) - 1;
            return checked(row, col, boardSize);
        }

        throw new CoordinateFormatException(
            "无法识别的坐标格式 \"" + s + "\"，请使用 列字母+行号（如 H8）或 行 列（如 8 8）");
    }

    /** 1 基行号与 0 基列索引的范围校验，越界时给出明确的合法范围提示。 */
    private static Position checked(int row, int col, int boardSize) {
        if (col < 0 || col >= boardSize) {
            throw new CoordinateFormatException(
                "列超出范围，合法列为 A~" + (char) ('A' + boardSize - 1));
        }
        if (row < 1 || row > boardSize) {
            throw new CoordinateFormatException(
                "行超出范围，合法行为 1~" + boardSize);
        }
        return new Position(row - 1, col);
    }
}
