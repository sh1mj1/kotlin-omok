package omok.model.rule.winning

import omok.model.Board
import omok.model.Position
import omok.model.rule.RuleAdapter

class ExactContinualWinCondition(private val continualStonesCount: Int) {
    fun isWin(
        board: Board,
        position: Position,
    ): Boolean {
        return RuleAdapter.abideWinningRule(board, position, continualStonesCount)
    }
}
