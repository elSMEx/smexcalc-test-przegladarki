import kotlin.test.Test
import kotlin.test.assertEquals

class EngineTest {
    @Test fun roundingHalfUp() {
        assertEquals(3.0, roundHalfUp(2.5, 0))
        assertEquals("0.13", formatRounded(roundHalfUp(0.125, 2), 2))
        assertEquals("1.0000", formatRounded(1.0, 4))
    }
    @Test fun reportHasAllCases() {
        assertEquals(CASES.size + 1, report().trim().lines().size)
    }
}
