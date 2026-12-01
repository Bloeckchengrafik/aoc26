import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {
    val testIn = """
        57
        57
        55
        57
        76
        78
        57
        45
        43
        78
        43
        76
        43
        78
        57
        45
        57
        76
        43
        43
        76
    """.trimIndent()

    @Test
    fun stage1() {
        val out = Day01.stage1(testIn)
        assertEquals(186276, out)
    }

    @Test
    fun stage2() {
        val out = Day01.stage2(testIn)
        assertEquals(193050, out)
    }
}