//Figures.kt
import kotlin.math.abs

enum class PieceType {
    PAWN,
    KNIGHT,
    BISHOP,
    ROOK,
    QUEEN,
    KING
}
enum class PieceColor {
    WHITE,
    BLACK
}

fun getPieceType(value: Int): PieceType? {
    when (abs(value)) {
        1 -> return PieceType.PAWN
        2 -> return PieceType.KNIGHT
        3 -> return PieceType.BISHOP
        4 -> return PieceType.ROOK
        5 -> return PieceType.QUEEN
        6 -> return PieceType.KING
        else -> return null
    }
}

fun getPieceColor(value: Int): PieceColor? {
    return when {
        value > 0 -> PieceColor.WHITE
        value < 0 -> PieceColor.BLACK
        else -> null
    }
}

data class Piece(
    val ptype: PieceType,
    val pcolor: PieceColor,
)

fun getPiece(value: Int): Piece? {
    val ptype = getPieceType(value)
    val pcolor = getPieceColor(value)

    if (ptype == null || pcolor == null) {
        return null
    }
    return Piece(ptype, pcolor)
}