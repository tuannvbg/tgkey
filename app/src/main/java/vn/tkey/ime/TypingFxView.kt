package vn.tkey.ime

import android.content.Context
import android.graphics.Canvas
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.Shader
import android.util.AttributeSet
import android.view.Choreographer
import android.view.View
import kotlin.math.abs

/**
 * Hieu ung khi go phim tren dai phia tren ban phim: cot nhac, song, guong, cham sang.
 * Moi lan cham phim day cac cot len, roi chung roi xuong. Hoc tu TKey (VisualizerView, che do Default).
 */
class TypingFxView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : View(context, attrs), Choreographer.FrameCallback {

    companion object {
        const val OFF = 0
        const val BARS = 1
        const val WAVE = 2
        const val MIRROR = 3
        const val DOTS = 4
        const val THEME_COUNT = 4

        private val THEMES = arrayOf(
            intArrayOf(0xFF00E5FF.toInt(), 0xFF7C4DFF.toInt(), 0xFFFF4081.toInt()),
            intArrayOf(0xFFFF9800.toInt(), 0xFFFF4081.toInt(), 0xFF9C27B0.toInt()),
            intArrayOf(0xFF00BCD4.toInt(), 0xFF3F51B5.toInt(), 0xFF00E676.toInt()),
            intArrayOf(0xFFF44336.toInt(), 0xFFFFEB3B.toInt(), 0xFF4CAF50.toInt(), 0xFF2196F3.toInt(), 0xFF9C27B0.toInt())
        )
    }

    var style: Int = OFF
        set(value) {
            field = value
            if (value == OFF) stop() else if (isAttachedToWindow) start()
            invalidate()
        }

    var themeIndex: Int = 0
        set(value) { field = value; shader = null; invalidate() }

    private val bars = FloatArray(28)
    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)
    private var shader: LinearGradient? = null
    private var last = 0L
    private var running = false

    /** Mot lan cham phim: day nang luong len, manh nhat o giua. */
    fun kick(strength: Float = 1f) {
        if (style == OFF) return
        val n = bars.size
        val center = n / 2
        for (i in 0 until n) {
            val d = abs(i - center).toFloat() / n
            val bell = (1f - d * 1.6f).coerceAtLeast(0f)
            bars[i] = (bars[i] + bell * strength * (0.7f + Math.random().toFloat() * 0.5f)).coerceAtMost(1.2f)
        }
        if (!running && isAttachedToWindow) start()
    }

    private fun start() {
        if (running || style == OFF) return
        running = true
        last = 0L
        Choreographer.getInstance().postFrameCallback(this)
    }

    private fun stop() {
        running = false
        Choreographer.getInstance().removeFrameCallback(this)
    }

    override fun doFrame(frameTimeNanos: Long) {
        if (!running) return
        val dt = if (last == 0L) 0.016f else ((frameTimeNanos - last) / 1e9f).coerceAtMost(0.05f)
        last = frameTimeNanos
        var alive = false
        for (i in bars.indices) {
            bars[i] = (bars[i] - dt * 2.2f).coerceAtLeast(0f)
            if (bars[i] > 0f) alive = true
        }
        invalidate()
        // Het nang luong thi ngung ve de khong ton pin; cham phim ke tiep se chay lai.
        if (alive) Choreographer.getInstance().postFrameCallback(this) else running = false
    }

    private fun ensureShader() {
        if (shader != null && width > 0) return
        shader = LinearGradient(0f, 0f, width.toFloat(), 0f, THEMES[themeIndex.coerceIn(0, THEMES.size - 1)], null, Shader.TileMode.CLAMP)
    }

    override fun onAttachedToWindow() {
        super.onAttachedToWindow()
        shader = null
    }

    override fun onDetachedFromWindow() {
        super.onDetachedFromWindow()
        stop()
    }

    override fun onWindowVisibilityChanged(visibility: Int) {
        super.onWindowVisibilityChanged(visibility)
        if (visibility != VISIBLE) stop()
    }

    override fun onDraw(canvas: Canvas) {
        if (width == 0 || style == OFF) return
        ensureShader()
        val n = bars.size
        val gap = width * 0.006f
        val bw = (width - gap * (n - 1)) / n
        val bot = height.toFloat()
        val bandH = bot
        val midY = bot / 2f
        paint.shader = shader
        when (style) {
            BARS -> for (i in 0 until n) {
                val bh = bars[i].coerceIn(0f, 1f) * bandH
                if (bh <= 0f) continue
                val x = i * (bw + gap)
                canvas.drawRoundRect(x, bot - bh, x + bw, bot, bw / 2, bw / 2, paint)
            }
            WAVE -> {
                val path = Path()
                for (i in 0 until n) {
                    val x = i * (bw + gap) + bw / 2
                    val y = bot - bars[i].coerceIn(0f, 1f) * bandH * 0.9f - bandH * 0.05f
                    if (i == 0) path.moveTo(x, y) else {
                        val px = (i - 1) * (bw + gap) + bw / 2
                        val py = bot - bars[i - 1].coerceIn(0f, 1f) * bandH * 0.9f - bandH * 0.05f
                        path.quadTo((px + x) / 2, (py + y) / 2, x, y)
                    }
                }
                paint.style = Paint.Style.STROKE
                paint.strokeWidth = bw * 0.6f
                paint.strokeCap = Paint.Cap.ROUND
                canvas.drawPath(path, paint)
                paint.style = Paint.Style.FILL
            }
            MIRROR -> for (i in 0 until n) {
                val bh = bars[i].coerceIn(0f, 1f) * bandH
                if (bh <= 0f) continue
                val x = i * (bw + gap)
                canvas.drawRoundRect(x, midY - bh / 2f, x + bw, midY + bh / 2f, bw / 2, bw / 2, paint)
            }
            DOTS -> for (i in 0 until n) {
                val v = bars[i].coerceIn(0f, 1f)
                val x = i * (bw + gap) + bw / 2
                val r = bw * (0.25f + v * 0.35f)
                val y = (bot - v * bandH * 0.8f - r).coerceIn(r, bot - r)
                canvas.drawCircle(x, y, r, paint)
            }
        }
        paint.shader = null
    }
}
