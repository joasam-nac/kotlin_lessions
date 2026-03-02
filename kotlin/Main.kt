package joakim.assignment

import kotlin.time.Duration
import kotlin.time.Duration.Companion.minutes

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    println(bandspelsHelper(200, 2, 60.minutes, 62.minutes))
    println(listBackwards(20))
    println(multiplikationsTabell(20, 3, 12))
    println(prima(67))
}

// 1a
fun bandspelsHelper(tapeLength: Int, usedTape: Int, startTime: Duration, endTime: Duration): Boolean {
    val neededLength = endTime - startTime
    val availableLength = tapeLength - usedTape
    return neededLength > Duration.ZERO && availableLength.minutes > neededLength
}

//2a
fun listBackwards(n: Int): List<Int> = (n downTo 0).filter { it % 2 == 0 }

//2b
fun multiplikationsTabell(tabell: Int, minsta: Int, storsta: Int):List<Int> = (minsta..storsta).map{tabell*it}

//2c
fun prima(tal: Int): Boolean = tal > 1 && (2..tal / 2).none { tal % it == 0 }