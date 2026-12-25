//Move.kt

enum class MoveType {
    NORMAL,
    CAPTURE,
    CASTLE,
    PROMOTION,
    EN_PASSANT
}

data class Move(
    val fromRow: Int,
    val toRow: Int,
    val fromCol: Int,
    val toCol: Int,
    val type: MoveType
)

//to be continued