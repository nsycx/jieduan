package com.gomoku.service.ai;

import com.gomoku.model.Board;
import com.gomoku.model.Piece;
import com.gomoku.model.Position;

/**
 * 人机对战策略接口（策略模式）。
 * 实现类只依赖棋盘数据模型，不感知控制台与流程编排，可自由替换升级。
 */
public interface AiStrategy {

    /** 根据当前棋盘为 aiPiece 选择落子坐标。棋盘保证存在至少一个空位。 */
    Position decide(Board board, Piece aiPiece);

    /** 策略名称，用于菜单展示。 */
    String name();
}
