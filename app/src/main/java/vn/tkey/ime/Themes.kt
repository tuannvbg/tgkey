package vn.tkey.ime

/**
 * Bang mau giao dien. Mot so bang mau tham khao tu VietTelex
 * (https://github.com/ptrinh/VietTelex, MIT License, (c) 2026 Phil Trinh),
 * themes/builtin-themes.json. Chi lay mau tinh; khong co hieu ung hay am thanh.
 */
data class Palette(val bg: Int, val key: Int, val special: Int, val ink: Int, val accent: Int,
                   val rim: Int = 0, val shadow: Int = 0)

/** [dark] la bang mau khi may dang o che do toi; mac dinh giong [light]. */
class ThemeDef(val id: String, val name: String, val light: Palette, val dark: Palette = light)

object Themes {

    private val SYSTEM_LIGHT = Palette(0xFFE8EAEE.toInt(), 0xFFFFFFFF.toInt(), 0xFFC9CDD4.toInt(), 0xFF1B1B1F.toInt(), 0xFF4C84FF.toInt())
    private val SYSTEM_DARK = Palette(0xFF1F1F23.toInt(), 0xFF3A3A40.toInt(), 0xFF2B2B30.toInt(), 0xFFFFFFFF.toInt(), 0xFF4C84FF.toInt())

    val ALL: List<ThemeDef> = listOf(
        ThemeDef("system", "Theo hệ thống", SYSTEM_LIGHT, SYSTEM_DARK),
        ThemeDef("light", "Sáng", SYSTEM_LIGHT),
        ThemeDef("dark", "Tối", SYSTEM_DARK),
        ThemeDef(
        "oled", "Tối OLED",
        light = Palette(0xFF000000.toInt(), 0xFF1C1C1E.toInt(), 0xFF3A3A3C.toInt(), 0xFFFFFFFF.toInt(), 0xFF0A84FF.toInt())
    ),
        ThemeDef(
        "contrast", "Tương phản cao",
        light = Palette(0xFF000000.toInt(), 0xFF141414.toInt(), 0xFF4D4D4D.toInt(), 0xFFFFFFFF.toInt(), 0xFFFFD60A.toInt())
    ),
        ThemeDef("glass", "iOS Glass",
            light = Palette(0xFFD1D5DB.toInt(), 0xFFFFFFFF.toInt(), 0xFFAEB3BE.toInt(), 0xFF000000.toInt(), 0xFF007AFF.toInt(),
                rim = 0x66FFFFFF.toInt(), shadow = 0x4D898A8D.toInt()),
            dark = Palette(0xFF1C1C1E.toInt(), 0xFF3A3A3C.toInt(), 0xFF2C2C2E.toInt(), 0xFFFFFFFF.toInt(), 0xFF0A84FF.toInt(),
                rim = 0x33FFFFFF.toInt(), shadow = 0x80000000.toInt())),
        ThemeDef(
        "iphone", "Kiểu iPhone",
        light = Palette(0xFFD1D4DB.toInt(), 0xFFFFFFFF.toInt(), 0xFFABB1BA.toInt(), 0xFF000000.toInt(), 0xFF007AFF.toInt()),
        dark = Palette(0xFF2B2B2D.toInt(), 0xFF6B6B6E.toInt(), 0xFF464648.toInt(), 0xFFFFFFFF.toInt(), 0xFF007AFF.toInt())
    ),
        ThemeDef(
        "neutral", "Xám trung tính",
        light = Palette(0xFFE8EAED.toInt(), 0xFFFFFFFF.toInt(), 0xFFD2D5DA.toInt(), 0xFF1F1F1F.toInt(), 0xFF5F6368.toInt()),
        dark = Palette(0xFF202124.toInt(), 0xFF3C4043.toInt(), 0xFF2D2E31.toInt(), 0xFFE8EAED.toInt(), 0xFF9AA0A6.toInt())
    ),
        ThemeDef(
        "sky", "Trời xanh",
        light = Palette(0xFFDAE9F8.toInt(), 0xFFF6FAFF.toInt(), 0xFFB3CFEE.toInt(), 0xFF14304C.toInt(), 0xFF2C6BB8.toInt()),
        dark = Palette(0xFF111E2E.toInt(), 0xFF1E324A.toInt(), 0xFF2B4566.toInt(), 0xFFDAE9F8.toInt(), 0xFF2C6BB8.toInt())
    ),
        ThemeDef(
        "mint", "Bạc hà",
        light = Palette(0xFFD9F2E7.toInt(), 0xFFF6FFFA.toInt(), 0xFFAFDDC9.toInt(), 0xFF173B30.toInt(), 0xFF1F7A5C.toInt()),
        dark = Palette(0xFF10241D.toInt(), 0xFF1D3B30.toInt(), 0xFF2A5244.toInt(), 0xFFD9F2E7.toInt(), 0xFF1F7A5C.toInt())
    ),
        ThemeDef(
        "lavender", "Oải hương",
        light = Palette(0xFFE8E2F6.toInt(), 0xFFFBF9FF.toInt(), 0xFFCBBFEA.toInt(), 0xFF2C2345.toInt(), 0xFF6A48C4.toInt()),
        dark = Palette(0xFF1C1830.toInt(), 0xFF2E2848.toInt(), 0xFF403862.toInt(), 0xFFE8E2F6.toInt(), 0xFF6A48C4.toInt())
    ),
        ThemeDef(
        "sage", "Xanh lá",
        light = Palette(0xFFE4EBE2.toInt(), 0xFFFBFCFA.toInt(), 0xFFA9BFA3.toInt(), 0xFF24331F.toInt(), 0xFF5E7F55.toInt()),
        dark = Palette(0xFF161C15.toInt(), 0xFF2A3328.toInt(), 0xFF4A5E45.toInt(), 0xFFE4EDE1.toInt(), 0xFF5E7F55.toInt())
    ),
        ThemeDef(
        "peach", "Hồng đào",
        light = Palette(0xFFFBE3E1.toInt(), 0xFFFFF8F7.toInt(), 0xFFF1C4BF.toInt(), 0xFF4A2226.toInt(), 0xFFC2505A.toInt()),
        dark = Palette(0xFF2A1A1C.toInt(), 0xFF45292D.toInt(), 0xFF5C3A3F.toInt(), 0xFFFBE3E1.toInt(), 0xFFC2505A.toInt())
    ),
        ThemeDef(
        "pink", "Hồng",
        light = Palette(0xFFFCDDE8.toInt(), 0xFFFFF5F9.toInt(), 0xFFF6B8CE.toInt(), 0xFF5A1F38.toInt(), 0xFFD94680.toInt()),
        dark = Palette(0xFF2B1520.toInt(), 0xFF472335.toInt(), 0xFF5E2F46.toInt(), 0xFFFCDDE8.toInt(), 0xFFD94680.toInt())
    ),
        ThemeDef(
        "valentine", "Valentine",
        light = Palette(0xFFFFE3E8.toInt(), 0xFFFFFFFF.toInt(), 0xFFFFD3DC.toInt(), 0xFF9B1035.toInt(), 0xFFD81B4A.toInt()),
        dark = Palette(0xFF2A0610.toInt(), 0xFF4E0D20.toInt(), 0xFF3D0918.toInt(), 0xFFFFE9EE.toInt(), 0xFFD81B4A.toInt())
    ),
        ThemeDef(
        "sea", "Biển",
        light = Palette(0xFFCDEBF2.toInt(), 0xFFFFF9EF.toInt(), 0xFFE9D4AE.toInt(), 0xFF0B3C5D.toInt(), 0xFF0E7C93.toInt()),
        dark = Palette(0xFF05263A.toInt(), 0xFF0F3D58.toInt(), 0xFF0A3049.toInt(), 0xFFE3F6FB.toInt(), 0xFF0E7C93.toInt())
    ),
        ThemeDef(
        "tetmai", "Tết mai vàng",
        light = Palette(0xFFFFF3D6.toInt(), 0xFFFFFDF6.toInt(), 0xFFF6E2B3.toInt(), 0xFF7A1414.toInt(), 0xFFC62828.toInt()),
        dark = Palette(0xFF2B1608.toInt(), 0xFF47260F.toInt(), 0xFF3A1E0C.toInt(), 0xFFFFE6A6.toInt(), 0xFFC62828.toInt())
    ),
        ThemeDef(
        "xmassnow", "Giáng sinh tuyết",
        light = Palette(0xFFE6F1FA.toInt(), 0xFFFFFFFF.toInt(), 0xFFD6E7F5.toInt(), 0xFF12324F.toInt(), 0xFFD32F2F.toInt()),
        dark = Palette(0xFF0C1A2C.toInt(), 0xFF1B2F49.toInt(), 0xFF15263D.toInt(), 0xFFE6F1FA.toInt(), 0xFFD32F2F.toInt())
    ),
        ThemeDef(
        "xmas", "Giáng sinh",
        light = Palette(0xFF0B3320.toInt(), 0xFF17573A.toInt(), 0xFF124A30.toInt(), 0xFFFFFFFF.toInt(), 0xFFD32F2F.toInt())
    ),
        ThemeDef(
        "tet", "Tết",
        light = Palette(0xFF8E1010.toInt(), 0xFFB71C1C.toInt(), 0xFF9C1414.toInt(), 0xFFFFD54F.toInt(), 0xFFF9A825.toInt())
    ),
        ThemeDef(
        "trungthu", "Trung Thu",
        light = Palette(0xFF0B1636.toInt(), 0xFF1A2A57.toInt(), 0xFF142352.toInt(), 0xFFFFF1D0.toInt(), 0xFFF59E2B.toInt())
    ),
        ThemeDef(
        "space", "Vũ trụ",
        light = Palette(0xFF070B1E.toInt(), 0xFF141A33.toInt(), 0xFF10162C.toInt(), 0xFFE8ECFF.toInt(), 0xFF3D5AFE.toInt())
    ),
        ThemeDef(
        "halloween", "Halloween",
        light = Palette(0xFF120A1C.toInt(), 0xFF2A1840.toInt(), 0xFF24123A.toInt(), 0xFFFFE8CC.toInt(), 0xFFFF7A1A.toInt())
    )
    )

    /** Ma cu: BLUE tung la "Xanh dương", nay la "sky". */
    private fun normalize(id: String): String = when (id.lowercase()) {
        "blue" -> "sky"
        else -> id.lowercase()
    }

    fun byId(id: String): ThemeDef = ALL.firstOrNull { it.id == normalize(id) } ?: ALL.first()

    fun resolve(id: String, systemNight: Boolean): Palette {
        val theme = byId(id)
        return if (systemNight) theme.dark else theme.light
    }
}
