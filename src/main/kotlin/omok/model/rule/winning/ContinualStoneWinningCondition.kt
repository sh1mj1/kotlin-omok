package omok.model.rule.winning

import omok.model.Board
import omok.model.Position
import omok.model.rule.ExactOverline
import omok.model.rule.RuleAdapter

class ContinualStoneWinningCondition(private val continualStonesCount: Int, private val exactOverline: ExactOverline) {
    fun isWin(
        board: Board,
        position: Position,
    ): Boolean {
        return RuleAdapter.abideWinningRule(board, position, continualStonesCount, exactOverline)
    }
}
