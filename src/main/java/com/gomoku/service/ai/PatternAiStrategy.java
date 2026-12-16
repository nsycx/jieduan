package com.gomoku.service.ai;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

/** 厉害一点的 AI：能认活四活三这些棋型，也会算对方下一步的威胁去堵。 */
public final class PatternAiStrategy implements AiStrategy {

    /** 防守权重略低于进攻，使 AI 优先取胜、其次堵截。 */
    private static final double DEFENSE_WEIGHT = 0.9;

    private static final int[][] DIRECTIONS = {
        {0, 1}, {1, 0}, {1, 1}, {1, -1}
    };

    @Override
    public Position decide(Board board, Piece aiPiece) {
        if (board.occupiedCount() == 0) {
            int mid = board.size() / 2;
            return new Position(mid, mid);
        }
        Position best = null;
        long bestScore = Long.MIN_VALUE;
        for (int r = 0; r < board.size(); r++) {
            for (int c = 0; c < board.size(); c++) {
                Position p = new Position(r, c);
                if (!board.isEmpty(p)) {
                    continue;
                }
                long attack = patternScore(board, p, aiPiece);
                long defend = patternScore(board, p, aiPiece.opposite());
                long score = attack + (long) (defend * DEFENSE_WEIGHT);
                if (score > bestScore) {
                    bestScore = score;
                    best = p;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("棋盘已满，无子可下");
        }
        return best;
    }

    @Override
    public String name() {
        return "棋型识别";
    }

    /** 单点四方向棋型权重之和。 */
    private long patternScore(Board board, Position p, Piece piece) {
        long total = 0;
        for (int[] dir : DIRECTIONS) {
            int count = 1
                + countSame(board, p, piece, dir[0], dir[1])
                + countSame(board, p, piece, -dir[0], -dir[1]);
            int openEnds = openEnds(board, p, piece, dir[0], dir[1]);
            total += patternWeight(count, openEnds);
        }
        return total;
    }

    /**
     * 棋型权重表。openEnds 为连子两端中空位的数量（0/1/2）：
     * 活型（两端皆空）价值远高于眠型（一端被堵）。
     */
    private long patternWeight(int count, int openEnds) {
        if (count >= 5) {
            return 1_000_000L;                       // 五连：直接取胜
        }
        if (count == 4) {
            if (openEnds == 2) {
                return 100_000L;                     // 活四：必胜点
            }
            if (openEnds == 1) {
                return 10_000L;                      // 冲四：需立即应对
            }
            return 0L;
        }
        if (count == 3) {
            if (openEnds == 2) {
                return 8_000L;                       // 活三
            }
            if (openEnds == 1) {
                return 500L;                         // 眠三
            }
            return 0L;
        }
        if (count == 2) {
            if (openEnds == 2) {
                return 300L;                         // 活二
            }
            if (openEnds == 1) {
                return 50L;                          // 眠二
            }
            return 0L;
        }
        return openEnds > 0 ? 10L : 0L;              // 孤子或被完全堵死
    }

    /** 统计沿 (dr,dc) 方向连子两端之后的空位数量（0~2）。 */
    private int openEnds(Board board, Position p, Piece piece, int dr, int dc) {
        int ends = 0;
        ends += isOpenEnd(board, p, piece, dr, dc);
        ends += isOpenEnd(board, p, piece, -dr, -dc);
        return ends;
    }

    /** 沿单个方向越过连续同色棋子后，下一格是否为空位。 */
    private int isOpenEnd(Board board, Position p, Piece piece, int dr, int dc) {
        int r = p.row() + dr;
        int c = p.col() + dc;
        while (r >= 0 && r < board.size() && c >= 0 && c < board.size()
               && board.pieceAt(new Position(r, c)) == piece) {
            r += dr;
            c += dc;
        }
        if (r >= 0 && r < board.size() && c >= 0 && c < board.size()
            && board.pieceAt(new Position(r, c)) == Piece.EMPTY) {
            return 1;
        }
        return 0;
    }

    private int countSame(Board board, Position p, Piece piece, int dr, int dc) {
        int count = 0;
        int r = p.row() + dr;
        int c = p.col() + dc;
        while (r >= 0 && r < board.size() && c >= 0 && c < board.size()
               && board.pieceAt(new Position(r, c)) == piece) {
            count++;
            r += dr;
            c += dc;
        }
        return count;
    }
}
