package omok.model.rule.library

import omok.model.rule.ExactOverline

class ContinualCountWinningRule(
    private val continualCount: Int,
    private val exactOverline: ExactOverline,
) : OmokRule() {
    override fun abide(
        board: List<List<Int>>,
        position: Pair<Int, Int>,
    ): Boolean = directions.map { direction -> checkWhiteWin(board, position, direction) }.contains(true)

    private fun checkWhiteWin(
        board: List<List<Int>>,
        position: Pair<Int, Int>,
        direction: Pair<Int, Int>,
    ): Boolean {
        val oppositeDirection = direction.let { (dx, dy) -> Pair(-dx, -dy) }
        val (stone1, blink1) = search(board, position, oppositeDirection)
        val (stone2, blink2) = search(board, position, direction)

        return when {
            blink1 + blink2 == 0 && exactOverline.map(continualCount, stone1 + stone2 + 1) -> true
            else -> false
        }
    }
}
