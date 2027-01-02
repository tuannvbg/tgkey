package vn.tkey.ime

import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.widget.TextView

/** Phim co mot ky hieu nho o goc tren ben phai (dau sac, huyen... tren phim Telex), hoc theo FunInput. */
class HintKeyView(context: Context) : TextView(context) {

    var corner: String? = null
        set(value) {
            field = value
            invalidate()
        }

    /** Ky hieu nho o goc duoi ben phai (vi du dau cau nhan bang cach giu phim). */
    var cornerLow: String? = null
        set(value) {
            field = value
            invalidate()
        }

    private val paint = Paint(Paint.ANTI_ALIAS_FLAG)

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        val d = resources.displayMetrics.density
        paint.textSize = 11f * d
        paint.color = currentTextColor
        paint.alpha = 150
        corner?.let { text ->
            canvas.drawText(text, width - 5f * d - paint.measureText(text), 3f * d - paint.ascent(), paint)
        }
        cornerLow?.let { text ->
            canvas.drawText(text, width - 5f * d - paint.measureText(text), height - 4f * d - paint.descent(), paint)
        }
    }
}
