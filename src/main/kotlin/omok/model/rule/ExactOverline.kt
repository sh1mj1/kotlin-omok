package omok.model.rule

enum class ExactOverline {
    ONLY_EXACT,
    CAN_OVERLINE,
    ;

    fun map(
        actualContinualCount: Int,
        standardContinualCount: Int,
    ): Boolean {
        return when (this) {
            ONLY_EXACT -> (actualContinualCount == standardContinualCount)

            CAN_OVERLINE -> (actualContinualCount >= standardContinualCount)
        }
    }
}
