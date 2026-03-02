package joakim.assignment

import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {

}

// 1a
fun bandspelsHelper(tapeLength: Int, usedTape: Int, startTime: Duration, endTime: Duration): Boolean {
    val neededLength = endTime - startTime
    val availableLength = tapeLength - usedTape
    return neededLength > Duration.ZERO && availableLength.minutes > neededLength
}

//2a
fun listBackwards(n: Int): List<Int> = (n downTo 0).filter { it % 2 == 0 }

