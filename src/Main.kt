//Main.kt
fun main() {
    initializeBoard()
    board()
    for (row in 0..7) {
        for (col in 0..7) {
            println(getPiece(board[row][col]))
        }
    }
    readMove()
    //chessgui()
}