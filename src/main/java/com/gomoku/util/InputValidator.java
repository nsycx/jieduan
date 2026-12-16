package com.gomoku.util;

import java.util.OptionalInt;

/**
 * 通用输入校验工具。纯函数式：只做校验与转换，不做任何 I/O 与循环控制，
 * 循环重试逻辑由 view 层的 InputReader 负责。
 */
public final class InputValidator {

    private InputValidator() {
    }

    /**
     * 尝试把原始输入解析为 [min, max] 范围内的整数。
     * 空输入、非数字、越界一律返回 empty，绝不抛出 NumberFormatException。
     */
    public static OptionalInt parseIntInRange(String raw, int min, int max) {
        if (raw == null) {
            return OptionalInt.empty();
        }
        String s = raw.trim();
        if (s.isEmpty()) {
            return OptionalInt.empty();
        }
        try {
            int value = Integer.parseInt(s);
            if (value < min || value > max) {
                return OptionalInt.empty();
            }
            return OptionalInt.of(value);
        } catch (NumberFormatException e) {
            return OptionalInt.empty();
        }
    }
}
