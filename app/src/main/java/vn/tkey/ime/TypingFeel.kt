package vn.tkey.ime

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator

/**
 * Do rung moi lan cham phim, nam muc tu nhe (0) den manh (4). Muc giua (2) giu dung
 * kieu rung cu cua TGKey (12 ms, bien do mac dinh). Hoc tu TKey (TypingFeel.kt).
 */
object TypingFeel {
    const val LEVELS = 5
    const val DEFAULT = 2
    private val DUR = longArrayOf(6, 9, 12, 20, 32)
    private val AMP = intArrayOf(40, 90, VibrationEffect.DEFAULT_AMPLITUDE, 200, 255)

    fun buzz(ctx: Context, level: Int) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return
        val v = ctx.getSystemService(Vibrator::class.java) ?: return
        if (!v.hasVibrator()) return
        val i = level.coerceIn(0, LEVELS - 1)
        val amp = if (v.hasAmplitudeControl()) AMP[i] else VibrationEffect.DEFAULT_AMPLITUDE
        v.vibrate(VibrationEffect.createOneShot(DUR[i], amp))
    }
}
