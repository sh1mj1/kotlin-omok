package omok.model.rule.winning

import omok.model.Position
import omok.model.Stone
import omok.model.StonePosition
import omok.model.initBoard
import omok.model.rule.ExactOverline
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

class ContinualStoneWinningConditionTest {
    private val playerStone = Stone.BLACK

    @Test
    fun `정확히 오목일 때만 승리한다면, 오목이 되면 승리한다`() {
        val winningCondition = ContinualStoneWinningCondition(5, ExactOverline.ONLY_EXACT)
        // given
        val board =
            initBoard(
                StonePosition(Position(3, 3), playerStone),
                StonePosition(Position(3, 4), playerStone),
                StonePosition(Position(3, 5), playerStone),
                StonePosition(Position(3, 6), playerStone),
                StonePosition(Position(3, 7), playerStone),
            )

        // when
        val actual = winningCondition.isWin(board, Position(3, 7))

        // then
        assertThat(actual).isTrue
    }

    @Test
    fun `정확히 오목일 때만 승리한다면, 오목이 안 되면 승리하지 않는다`() {
        val winningCondition = ContinualStoneWinningCondition(5, ExactOverline.ONLY_EXACT)
        // given
        val board =
            initBoard(
                StonePosition(Position(3, 3), playerStone),
                StonePosition(Position(4, 3), playerStone),
                StonePosition(Position(5, 3), playerStone),
                StonePosition(Position(6, 3), playerStone),
                StonePosition(Position(1, 3), playerStone),
            )

        // when
        val actual = winningCondition.isWin(board, Position(1, 3))

        // then
        assertThat(actual).isFalse
    }

    @Test
    fun `오목 이상일 때 승리한다면, 육몽이 되면 승리한다`() {
        // given
        val winningCondition = ContinualStoneWinningCondition(6, ExactOverline.CAN_OVERLINE)

        val board =
            initBoard(
                StonePosition(Position(3, 3), playerStone),
                StonePosition(Position(3, 4), playerStone),
                StonePosition(Position(3, 6), playerStone),
                StonePosition(Position(3, 7), playerStone),
                StonePosition(Position(3, 8), playerStone),
            )

        // when
        val actual = winningCondition.isWin(board, Position(3, 5))

        // then
        assertThat(actual).isTrue
    }

    @Test
    fun `사목 이상일 때 승리한다면, 오목일 때 승리한다`() {
        val winningCondition = ContinualStoneWinningCondition(4, ExactOverline.CAN_OVERLINE)

        // given
        val board =
            initBoard(
                StonePosition(Position(3, 3), playerStone),
                StonePosition(Position(4, 3), playerStone),
                StonePosition(Position(5, 3), playerStone),
                StonePosition(Position(7, 3), playerStone),
            )

        // when
        val actual = winningCondition.isWin(board, Position(6, 3))

        // then
        assertThat(actual).isTrue
    }

    @Test
    fun `정확히 육목일 때만 승리한다면 육목일 때 승리한다`() {
        val winningCondition = ContinualStoneWinningCondition(6, ExactOverline.ONLY_EXACT)

        // given
        val board =
            initBoard(
                StonePosition(Position(3, 3), playerStone),
                StonePosition(Position(3, 4), playerStone),
                StonePosition(Position(3, 5), playerStone),
                StonePosition(Position(3, 6), playerStone),
                StonePosition(Position(3, 7), playerStone),
            )

        // when
        val actual = winningCondition.isWin(board, Position(3, 8))

        // then
        assertThat(actual).isTrue
    }
}
