package com.gomoku.util;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;

import org.junit.Test;

import com.gomoku.model.Position;

public class CoordinateParserTest {

    /** H8 是列字母 + 1 基行号，内部存成 0 基。 */
    @Test
    public void parsesLetterForm() {
        assertEquals(new Position(7, 7), CoordinateParser.parse("H8", 15));
        assertEquals(new Position(0, 0), CoordinateParser.parse("a1", 15));
    }

    /** 字母形式允许中间空格，大小写不敏感。 */
    @Test
    public void letterFormAllowsSpacesAndCase() {
        assertEquals(new Position(11, 0), CoordinateParser.parse("a 12", 15));
    }

    /** 行 列 的纯数字形式。 */
    @Test
    public void parsesNumberPairForm() {
        assertEquals(new Position(7, 8), CoordinateParser.parse("8 9", 15));
    }

    /** 越界和格式错误都抛 CoordinateFormatException，由界面转成友好提示。 */
    @Test
    public void rejectsOutOfRangeAndBadFormat() {
        assertBadFormat("Z1", "列越界");
        assertBadFormat("A16", "行越界");
        assertBadFormat("", "空输入");
        assertBadFormat("abc", "无法识别");
    }

    private void assertBadFormat(String raw, String caseName) {
        try {
            CoordinateParser.parse(raw, 15);
            fail("应该拒绝: " + caseName);
        } catch (CoordinateFormatException expected) {
            // 预期行为
        }
    }
}
