//Board.kt
import kotlin.system.exitProcess

//Simple board generation
val blackbackrank = intArrayOf(-4,-2,-3,-5,-6,-3,-2,-4)
val blackpawns = intArrayOf(-1,-1,-1,-1,-1,-1,-1,-1)

val whitebackrank = intArrayOf(4,2,3,5,6,3,2,4)
val whitepawns = intArrayOf(1,1,1,1,1,1,1,1)

val board = Array(8) { IntArray(8) }
var color = readln()
var posnum = 1
var poslet = "e"
var testauslesung = 1

fun initializeBoard() {
    if (color == "1") {
        for (i in 0..7) {
            board[7][i] = whitebackrank[i]
            board[6][i] = whitepawns[i]
            board[1][i] = blackpawns[i]
            board[0][i] = blackbackrank[i]
        }


    }
if (color == "0") {
    for (i in 7 downTo 0) {
        board[7][i] = whitebackrank[i]
        board[6][i] = whitepawns[i]
        board[1][i] = blackpawns[i]
        board[0][i] = blackbackrank[i]


    }
}
}


fun board() {
    if (color == "1") {


            for(i in 0..7) {
        println(board[i].contentToString())
                    }
                    println()
                }
    else if  (color == "0") {
        for(i in 7 downTo 0) {
            println(board[i].contentToString())
        }
        println()
    }
else{
    println("Invalid Color")
        exitProcess(5)
}
}

