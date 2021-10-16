package ch.zhaw.moba1.gameoflife

import org.junit.Test

import org.junit.Assert.*
import kotlin.random.Random

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun gameOfLife() {
        val oldBoard = Array(10) { _ -> Array(10) { _ -> Random.nextInt(0,2) } }
        val newBoard = Array(10) {Array(10) {0} };

        println("Old Board")
        for (row in oldBoard) {
            println(row.contentToString())
        }
        for (i in oldBoard.indices) {
            for (j in oldBoard[i].indices) {
                val lifeCounter = countLivingNeighbours(oldBoard, i,j)
                val oldState = oldBoard[i][j]

                when (lifeCounter) {

                    0,1 -> newBoard[i][j] = 0
                    2 -> if (oldState == 1) newBoard[i][j] = 1
                    3 -> newBoard[i][j] = 1
                    else -> { // Note the block
                        newBoard[i][j] = 0
                    }
                }
            }
        }
        println("New Board")
        for (row in newBoard) {
            println(row.contentToString())
        }
    }

    private fun countLivingNeighbours(board: Array<Array<Int>>, row: Int, col: Int): Int {
        val top = row-1
        val left = col-1
        val right = col+1
        val bottom = row+1
        var counter = 0

        for (i in top..bottom) {
            if (i < 0) continue
            else if (i>9) continue

            for (j in left..right) {
                if (j<0) continue
                else if (j>9) continue
                if (i == row && j == col) {
                    continue;
                } else {
                    if (board[i][j] == 1) {
                        counter++
                    }
                }
            }
        }
        return counter;
    }
}