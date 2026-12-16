package com.gomoku.view;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

/**
 * 棋盘渲染器。把 Board 的数据状态转换为对齐整齐的文本棋盘。
 *
 * 对齐方案：棋子符号（● ○ ＋）与行号均为全角/双字符宽度，列头每格占 3 列，
 * 确保行列整齐。
 */
public final class BoardRenderer {

    /** 全角加号，作为空位符号，与 ● ○ 保持等宽。 */
    private static final char EMPTY_SYMBOL = '＋';

    public String render(Board board) {
        int size = board.size();
        StringBuilder sb = new StringBuilder(size * (size + 2) * 4 + 64);

        appendColumnHeader(sb, size);
        for (int r = 0; r < size; r++) {
            appendRowNumber(sb, r);
            for (int c = 0; c < size; c++) {
                sb.append(symbolOf(board.pieceAt(new Position(r, c)))).append(' ');
            }
            sb.append(System.lineSeparator());
        }
        appendColumnHeader(sb, size);
        return sb.toString();
    }

    private void appendColumnHeader(StringBuilder sb, int size) {
        sb.append("   ");
        for (int c = 0; c < size; c++) {
            sb.append(' ').append((char) ('A' + c)).append(' ');
        }
        sb.append(System.lineSeparator());
    }

    private void appendRowNumber(StringBuilder sb, int row) {
        if (row + 1 < 10) {
            sb.append(' ').append(row + 1).append(' ');
        } else {
            sb.append(row + 1).append(' ');
        }
    }

    private char symbolOf(Piece piece) {
        if (piece == Piece.BLACK) {
            return '●';
        }
        if (piece == Piece.WHITE) {
            return '○';
        }
        return EMPTY_SYMBOL;
    }
}
