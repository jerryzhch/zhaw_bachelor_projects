import kotlin.random.Random

var simField = Array(15) { Array(30) {Random.nextInt(0, 2)} }

fun main() {
    println("Generation 0:")
    printFormattedField(simField)
    
    nextGeneration()
    
    println("\nGeneration 1:")
    printFormattedField(simField)
}

fun nextGeneration() {
    var newField = Array(simField.size) { Array(simField[0].size) {0} }
    for(x in 0..simField.size-1) {
        for(y in 0..simField[x].size-1) {
            var neighbourCount = getNeighbourCount(x, y)
            if((simField[x][y] == 1 && 2 <= neighbourCount && neighbourCount <= 3)
              || (simField[x][y] == 0 && neighbourCount == 3)) {
                newField[x][y] = 1;
            }
        }
    }
    simField = newField
}

fun getNeighbourCount(x: Int, y: Int): Int {
    var neighbourCount = 0
    for(relativeX in -1..1) {
        for(relativeY in -1..1) {
            if(coordsInBounds(x + relativeX, y + relativeY) 
               && !(relativeX == 0 && relativeY == 0) 
               && simField[x + relativeX][y + relativeY] == 1) {
                neighbourCount++
            }
        }
    }
    return neighbourCount
}

fun coordsInBounds(x: Int, y: Int): Boolean {
    return (0 <= x && x < simField.size) 
    && (0 <= y && y < simField[0].size)
}

fun printFormattedField(fieldToPrint: Array<Array<Int>>) {
    for(row in fieldToPrint) {
   		println(row.contentToString().replace(Regex("[\\[\\], ]"), "")
                .replace("0","░").replace("1","█"))
    }
}