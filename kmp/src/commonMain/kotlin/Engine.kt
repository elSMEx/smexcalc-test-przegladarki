import kotlin.math.exp
import kotlin.math.floor
import kotlin.math.ln
import kotlin.math.pow

const val ENGINE_VERSION = "synt-1"

data class Case(val id: Int, val a: Double, val b: Double, val c: Double, val d: Double, val e: Double)

fun syntheticFormula(a: Double, b: Double, c: Double, d: Double, e: Double): Double =
    a * (b / c).pow(d) * exp(-e / 10.0) + ln(1.0 + a)

fun roundHalfUp(x: Double, digits: Int): Double {
    val f = 10.0.pow(digits)
    return floor(x * f + 0.5) / f
}

fun basicArithmetic(a: Double, b: Double, c: Double): Double = (a * b + c) / (b - c + 7.0)

val CASES: List<Case> = listOf(
    Case(1, 1.0, 1.0, 1.0, 1.0, 0.0),
    Case(2, 72.5, 1.73, 1.80, 2.0, 3.0),
    Case(3, 0.5, 88.4, 61.9, -1.209, 4.5),
    Case(4, 120.0, 0.7, 0.9, -0.302, 12.0),
    Case(5, 0.001, 2.0, 3.0, 0.5, 0.1),
    Case(6, 1000.0, 10.0, 0.1, 0.25, 50.0),
    Case(7, 45.25, 1.0, 1.0, 3.0, 9.99),
    Case(8, 3.3333333333, 7.0, 3.0, 1.5, 2.2),
    Case(9, 65.0, 0.95, 0.7, -0.329, 7.0),
    Case(10, 18.0, 160.0, 100.0, 2.0, 0.0),
    Case(11, 99.99, 0.333, 0.777, 0.411, 1.0),
    Case(12, 0.1, 0.2, 0.3, 0.7, 0.3),
    Case(13, 250.0, 5.5, 5.4, 10.0, 20.0),
    Case(14, 7.77, 123.456, 654.321, -2.5, 6.0),
    Case(15, 1.5, 1.5, 1.5, 1.5, 1.5),
    Case(16, 42.0, 0.9938, 1.0, 40.0, 0.5),
    Case(17, 80.0, 1.012, 1.0, 1.0, 0.0),
    Case(18, 0.0, 1.0, 2.0, 1.0, 1.0),
    Case(19, 500.0, 0.01, 0.02, 0.15, 30.0),
    Case(20, 2.5, 3.5, 4.5, 5.5, 6.5),
    Case(21, 60.0, 1.159, 1.0, 1.0, 2.0),
    Case(22, 13.0, 0.85, 0.85, 0.0, 13.0),
    Case(23, 9.0, 2.0, 1.0, 0.5, 0.0),
    Case(24, 33.3, 0.6, 0.6, -0.544, 8.8),
    Case(25, 1.0E6, 1.0E-3, 1.0E-2, 0.3, 100.0)
)

data class Row(val id: Int, val formulaBits: String, val formulaRounded: Double, val basicBits: String, val basicRounded: Double)

fun bits(x: Double): String = x.toRawBits().toULong().toString(16).padStart(16, '0')

fun computeAll(): List<Row> = CASES.map {
    val f = syntheticFormula(it.a, it.b, it.c, it.d, it.e)
    val g = basicArithmetic(it.a, it.b, it.c)
    Row(it.id, bits(f), roundHalfUp(f, 2), bits(g), roundHalfUp(g, 4))
}

fun formatRounded(x: Double, digits: Int): String {
    val neg = x < 0
    val scaled = floor(kotlin.math.abs(x) * 10.0.pow(digits) + 0.5).toLong()
    val s = scaled.toString().padStart(digits + 1, '0')
    val out = s.substring(0, s.length - digits) + "." + s.substring(s.length - digits)
    return if (neg) "-$out" else out
}

fun report(): String = buildString {
    appendLine("engine=$ENGINE_VERSION")
    for (r in computeAll()) {
        appendLine("${r.id};${r.formulaBits};${formatRounded(r.formulaRounded, 2)};${r.basicBits};${formatRounded(r.basicRounded, 4)}")
    }
}
