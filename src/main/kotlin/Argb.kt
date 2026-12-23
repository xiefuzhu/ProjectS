package cn.mc00

object Argb {
    fun pack(
        a: Int,
        r: Int,
        g: Int,
        b: Int
    ): Int {
        require(a in 0..255)
        require(r in 0..255)
        require(g in 0..255)
        require(b in 0..255)
        return (a shl 24) or (r shl 16) or (g shl 8) or b

    }
    fun alpha(color: Int):Int=(color ushr 24)and 0xff
    fun red(color: Int):Int=(color ushr 16)and 0xff
    fun green(color: Int):Int=(color ushr 8)and 0xff
    fun blue(color: Int):Int=color and 0xff

}