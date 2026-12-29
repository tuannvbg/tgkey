package vn.tkey.engine

import kotlin.test.Test

/** Diagnostic only: prints what the keyboard shows after every key. No assertions. */
class EnglishTraceTest {

    private fun trace(method: Method, keys: String): String {
        val engine = VietnameseEngine(method)
        var committed = ""
        val steps = StringBuilder()
        for (k in keys) {
            val out = engine.feed(k)
            val shown: String
            if (!k.isLetterOrDigit()) { committed += out; shown = committed } else shown = committed + out
            steps.append(shown).append(" | ")
        }
        return steps.toString()
    }

    @Test fun printTraces() {
        val words = listOf("perpl", "perplexity", "perrplexity", "test", "tesst", "index.html", "index.Html")
        for (method in Method.values()) {
            for (w in words) println("TRACE $method $w -> " + trace(method, w))
        }
    }
}
