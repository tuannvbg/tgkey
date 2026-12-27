package vn.tkey.engine

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Doc bo ca dung chung tu testcases.csv, cung file ma run_tests.py cua Python dung.
 * File nam o src/test/resources/testcases.csv.
 */
class CsvCaseTest {

    private data class Case(
        val id: String,
        val method: Method,
        val keys: String,
        val expected: String,
        val note: String,
        val validate: Boolean,
        val english: Boolean,
        val expectedTone: Int?,
        val undoSteps: Int,
        val undoText: String
    )

    private fun loadCases(): List<Case> {
        val stream = javaClass.classLoader?.getResourceAsStream("testcases.csv")
            ?: error("Khong tim thay testcases.csv trong resources")
        val lines = stream.bufferedReader(Charsets.UTF_8).readLines()
            .filter { it.isNotBlank() }
        val header = lines.first().split(",")
        val index = header.withIndex().associate { it.value to it.index }

        return lines.drop(1).map { line ->
            val cells = splitCsv(line)
            val methodKey = cells[index.getValue("method")]
            Case(
                id = cells[index.getValue("id")],
                method = when (methodKey) {
                    "telex" -> Method.TELEX
                    "vni" -> Method.VNI
                    "mswin" -> Method.MICROSOFT_WINDOWS
                    "msuni" -> Method.MICROSOFT_UNIKEY
                    else -> error("Kieu go la: $methodKey")
                },
                keys = cells[index.getValue("keys")],
                expected = cells[index.getValue("expected")],
                note = cells[index.getValue("note")],
                validate = cells[index.getValue("validate")].toBoolean(),
                english = cells[index.getValue("english")].toBoolean(),
                expectedTone = cells[index.getValue("expectedTone")]
                    .trim().takeIf { it != "-" }?.toInt(),
                undoSteps = cells[index.getValue("undoSteps")].trim().toInt(),
                undoText = cells[index.getValue("undoText")].trim()
            )
        }
    }

    /** Tach dong CSV, ho tro o co dau ngoac kep. */
    private fun splitCsv(line: String): List<String> {
        val out = ArrayList<String>()
        val sb = StringBuilder()
        var quoted = false
        var i = 0
        while (i < line.length) {
            val c = line[i]
            when {
                c == '"' && quoted && i + 1 < line.length && line[i + 1] == '"' -> {
                    sb.append('"'); i++
                }
                c == '"' -> quoted = !quoted
                c == ',' && !quoted -> { out.add(sb.toString()); sb.clear() }
                else -> sb.append(c)
            }
            i++
        }
        out.add(sb.toString())
        return out
    }

    private data class Outcome(
        val text: String,
        val tonePosition: Int?,
        val undoSteps: Int,
        val undoText: String
    )

    private fun type(method: Method, keys: String, validate: Boolean, english: Boolean): Outcome {
        val engine = VietnameseEngine(method, validate = validate, englishDetection = english)
        var committed = ""
        var shown = ""
        for (k in keys) {
            val out = engine.feed(k)
            if (!k.isLetterOrDigit()) { committed += out; shown = committed } else shown = committed + out
        }
        val tone = engine.tonePosition
        val states = ArrayList<String>()
        while (true) {
            val state = engine.undo() ?: break
            states.add(state)
        }
        return Outcome(shown, tone, states.size, if (states.isEmpty()) "-" else states.joinToString("|"))
    }

    @Test fun moiDongCoDuBonCotKiemTra() {
        for (case in loadCases()) {
            assertTrue(case.expected.isNotEmpty(), "${case.id}: thieu expected")
            assertTrue(case.undoSteps >= 0, "${case.id}: undoSteps am")
            if (case.undoText != "-") {
                assertEquals(
                    case.undoSteps,
                    case.undoText.split("|").size,
                    "${case.id}: so buoc lui khong khop chuoi"
                )
            } else {
                assertEquals(0, case.undoSteps, "${case.id}: co buoc lui nhung chuoi rong")
            }
        }
    }

    @Test fun chayBoCaCsv() {
        val cases = loadCases()
        assertTrue(cases.size >= 90, "bo ca qua it: ${cases.size}")
        val failures = ArrayList<String>()
        for (case in cases) {
            val outcome = type(case.method, case.keys, case.validate, case.english)
            val problems = ArrayList<String>()
            if (outcome.text != case.expected) {
                problems.add("chu: '${outcome.text}' != '${case.expected}'")
            }
            if (case.expectedTone != null && outcome.tonePosition != case.expectedTone) {
                problems.add("vi tri dau: ${outcome.tonePosition} != ${case.expectedTone}")
            }
            if (outcome.undoSteps != case.undoSteps) {
                problems.add("hoan tac: ${outcome.undoSteps} buoc != ${case.undoSteps}")
            }
            if (case.undoText != "-" && outcome.undoText != case.undoText) {
                problems.add("chuoi lui: '${outcome.undoText}' != '${case.undoText}'")
            }
            if (problems.isNotEmpty()) {
                failures.add(
                    "${case.id} [${case.method} v=${case.validate} e=${case.english}] " +
                        "'${case.keys}': " + problems.joinToString("; ") + " (${case.note})"
                )
            }
        }
        assertTrue(failures.isEmpty(), "Cac ca hong:\n" + failures.joinToString("\n"))
    }
}
