package com.gomoku.view;

import java.util.NoSuchElementException;
import java.util.Scanner;

import com.gomoku.model.Position;
import com.gomoku.util.CoordinateFormatException;
import com.gomoku.util.CoordinateParser;
import com.gomoku.util.InputValidator;

/** 读键盘输入。都按整行读，输错了就提示重新输，不会抛异常崩掉。 */
public final class InputReader {

    private final Scanner scanner;

    public InputReader() {
        this.scanner = new Scanner(System.in);
    }

    /** 读一行输入去掉首尾空格。输入流关了返回 null。 */
    public String readLine(String prompt) {
        System.out.print(prompt);
        try {
            String line = scanner.nextLine();
            return line == null ? null : line.trim();
        } catch (NoSuchElementException | IllegalStateException e) {
            return null;
        }
    }

    /**
     * 循环读取 [min, max] 范围内的菜单选项。空回车、非数字、越界均提示重输。
     * 输入流关闭时返回 min - 1，供上层识别为退出信号。
     */
    public int readMenuChoice(String prompt, int min, int max) {
        while (true) {
            String raw = readLine(prompt);
            if (raw == null) {
                System.out.println();
                System.out.println("[提示] 输入流已关闭，程序即将退出。");
                return min - 1;
            }
            java.util.OptionalInt value = InputValidator.parseIntInRange(raw, min, max);
            if (value.isPresent()) {
                return value.getAsInt();
            }
            System.out.println("  [无效输入] 收到 \"" + raw + "\"，请输入 " + min + "~" + max + " 之间的整数。");
        }
    }

    /**
     * 循环读取棋盘坐标。格式错误、越界、空输入均提示重输，直到拿到合法坐标。
     * 输入流关闭时返回 null。
     */
    public Position readPosition(String prompt, int boardSize) {
        while (true) {
            String raw = readLine(prompt);
            if (raw == null) {
                System.out.println();
                System.out.println("[提示] 输入流已关闭，程序即将退出。");
                return null;
            }
            try {
                return CoordinateParser.parse(raw, boardSize);
            } catch (CoordinateFormatException e) {
                System.out.println("  [无效输入] " + e.getMessage());
            }
        }
    }
}
