import util.Day

object Day01 : Day<Int, Int> {
    override fun stage1(input: String): Int {
        val inp = input.lines().map { it.toInt() }
        val counts = inp.toSet().associateWith { v -> inp.count { it == v } }.toMutableMap()
        var mul = 1
        repeat(3) {
            val maxThisIter = counts.maxBy { it.value }.key
            mul *= maxThisIter
            counts.remove(maxThisIter)
        }
        return mul
    }

    override fun stage2(input: String): Int {
        val inp = input.lines().map { it.toInt() }
        val counts = inp.toSet().associateWith { v -> inp.count { it == v } }.toMutableMap()
        var mul = 1
        repeat(3) {
            val minThisIter = counts.minBy { it.value }.key
            mul *= minThisIter
            counts.remove(minThisIter)
        }
        return mul
    }
}
