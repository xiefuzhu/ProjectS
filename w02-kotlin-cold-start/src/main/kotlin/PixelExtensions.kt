package cn.mc00


    fun Int.toGray():Int{
        val a = Argb.alpha(this)
        val r= Argb.red(this)
        val g= Argb.green(this)
        val b = Argb.blue(this)
        val gray=(r*299+g*587+b*114+500)/1000
        return Argb.pack(a,gray,gray,gray)
    }
fun IntArray.mirrorRows(width: Int): IntArray {
    require(width > 0 && size % width == 0)

    val result = IntArray(size)
    val height = size / width

    for (y in 0 until height) {
        for (x in 0 until width) {
            val oldIndex = y * width + x
            val newIndex = y * width + (width - 1 - x)

            result[newIndex] = this[oldIndex]
        }
    }

    return result
}
