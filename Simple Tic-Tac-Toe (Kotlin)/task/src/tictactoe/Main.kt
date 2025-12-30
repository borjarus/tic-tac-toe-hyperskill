package tictactoe

fun main() {
    var input = readln().replace(" ", "_")
    var grid = input.toCharArray()

    printGrid(grid)

    while (true) {
        val coords = readln().trim().split(" ")
        if (coords.size != 2) {
            println("You should enter numbers!")
            continue
        }

        val rowStr = coords[0]
        val colStr = coords[1]

        val row = try { rowStr.toInt() } catch (e: NumberFormatException) { 0 }
        val col = try { colStr.toInt() } catch (e: NumberFormatException) { 0 }

        if (row == 0 || col == 0) {
            println("You should enter numbers!")
            continue
        }

        if (row < 1 || row > 3 || col < 1 || col > 3) {
            println("Coordinates should be from 1 to 3!")
            continue
        }

        val pos = (row - 1) * 3 + (col - 1)
        if (grid[pos] != '_') {
            println("This cell is occupied! Choose another one!")
            continue
        }

        grid[pos] = 'X'
        break
    }

    printGrid(grid)
}

fun printGrid(grid: CharArray) {
    println("---------")
    println("| ${grid[0]} ${grid[1]} ${grid[2]} |")
    println("| ${grid[3]} ${grid[4]} ${grid[5]} |")
    println("| ${grid[6]} ${grid[7]} ${grid[8]} |")
    println("---------")
}

//fun main() {
//    val input = readln().replace(" ", "_")
//    println("---------")
//    println("| ${input[0]} ${input[1]} ${input[2]} |")
//    println("| ${input[3]} ${input[4]} ${input[5]} |")
//    println("| ${input[6]} ${input[7]} ${input[8]} |")
//    println("---------")
//
//    val xCount = input.count { it == 'X' }
//    val oCount = input.count { it == 'O' }
//    val xWins = checkWin(input, 'X')
//    val oWins = checkWin(input, 'O')
//
//    val xMoreO = xCount > oCount + 1
//    val oMoreX = oCount > xCount + 1
//
//    when {
//        xWins && oWins -> println("Impossible")
//        xMoreO || oMoreX -> println("Impossible")
//        xWins -> println("X wins")
//        oWins -> println("O wins")
//        input.none { it == '_' } -> println("Draw")
//        else -> println("Game not finished")
//    }
//}
//
//data class WinPositions(val a: Int, val b: Int, val c: Int)
//
//fun checkWin(input: String, player: Char): Boolean {
//    val wins = listOf(
//        WinPositions(0,1,2), // rows
//        WinPositions(3,4,5),
//        WinPositions(6,7,8),
//        WinPositions(0,3,6), // columns
//        WinPositions(1,4,7),
//        WinPositions(2,5,8),
//        WinPositions(0,4,8),
//        WinPositions(2,4,6), // diagonals
//    )
//    return wins.any { (i1, i2, i3) ->
//        input[i1] == player && input[i2] == player && input[i3] == player
//    }
//}