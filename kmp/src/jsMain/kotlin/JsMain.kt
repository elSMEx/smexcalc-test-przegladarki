fun main() {
    val text = report()
    val g: dynamic = js("globalThis")
    g.smexEngineVersion = ENGINE_VERSION
    g.smexEngineReport = text
    if (js("typeof window === 'undefined'") as Boolean) print(text)
}
