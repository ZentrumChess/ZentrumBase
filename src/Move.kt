import kotlin.system.exitProcess

//Move.kt
var inputvalid: Boolean? = null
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

//fun Move() {
//    println("move: ")
//    var input = readln()
//    if (input == "") {
//        inputvalid = false
//    }
//    if (input.length == 6) {
//        inputvalid = true
//
//        val pieceType = when (input[0]) {
//            'p' -> PieceType.PAWN
//            'r' -> PieceType.ROOK
//            'b' -> PieceType.BISHOP
//            'q' -> PieceType.QUEEN
//            'k' -> PieceType.KING
//            'n' -> PieceType.KNIGHT
//            else -> null
//        }
//        if (input[3] == '-') {
//            inputvalid = true
//        } else
//            inputvalid = false
//        if (pieceType == null)
//            inputvalid = false
//        val fromCol = input[1]
//        val fromRow = input[2]
//        val toCol = input[4]
//        val toRow = input[5]
//        } else
//            inputvalid = false
// }


fun readMove() {
    println("move: ")
    var input = readln()
    if (input == "") {
        inputvalid = false
    } else
        if (input[1] in 'a'..'h') {
            if (input[2] in '1'..'8') {
                if (input[4] in 'a'..'h') {
                    if (input[5] in '1'..'8') {
                        if (input.length == 6) {
                            if (input[3] == '-') {
                                inputvalid = true
                                val pieceType = when (input[0]) {
                                    'p' -> PieceType.PAWN
                                    'r' -> PieceType.ROOK
                                    'b' -> PieceType.BISHOP
                                    'q' -> PieceType.QUEEN
                                    'k' -> PieceType.KING
                                    'n' -> PieceType.KNIGHT
                                    else -> null


                                }
                                if (pieceType == null) {
                                    inputvalid = false
                                }
                            } else inputvalid = false
                        } else inputvalid = false
                    } else inputvalid = false

                    if (inputvalid == true) {
                        val fromCol = input[1]
                        val fromRow = input[2]
                        val toCol = input[4]
                        val toRow = input[5]
                    } else inputvalid = false
                } else inputvalid = false
            } else inputvalid = false
        } else inputvalid = false
    }
//to be continued