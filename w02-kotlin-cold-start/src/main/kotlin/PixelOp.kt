package cn.mc00

typealias PixelOp = (Int) -> Int

fun IntArray.mapPixels(op: PixelOp): IntArray {
    val result = IntArray(this.size)
    for (i in this.indices) {
        result[i] = op(this[i])

    }

    return result

}

val invert: PixelOp = { pixel ->
    val a = (pixel ushr 24) and 0xff
    val r = (pixel ushr 16) and 0xff
    val g = (pixel ushr 8) and 0xff
    val b = pixel and 0xff
    val temp = (a shl 24) or ((255 - r) shl 16) or ((255 - g) shl 8) or (255 - b)
    temp
}

val brighten: PixelOp = { pixel ->
    val a = (pixel ushr 24) and 0xff
    val r = (((pixel ushr 16) and 0xff) + 40).coerceAtMost(255)
    val g = (((pixel ushr 8) and 0xff) + 40).coerceAtMost(255)
    val b = ((pixel and 0xff) + 40).coerceAtMost(255)
    val temp = (a shl 24) or (r shl 16) or (g shl 8) or b
    temp
}

