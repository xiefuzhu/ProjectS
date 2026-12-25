package cn.mc00

class PixelFrame(

    val metadata: FrameMetadata,
    sourcePixels: IntArray? = null
) {


    val width: Int
        get() = metadata.width

    val height: Int
        get() = metadata.height

    val id: String
        get() = metadata.id


    val timestampNanos: Long
        get() = metadata.timestampNanos

    val resolution: String
        get() = metadata.resolution

    val pixelCount: Int
        get() = pixels.size

    val byteCount: Long
        get() = pixels.size.toLong() * Int.SIZE_BYTES

    fun getPixel(x: Int, y: Int): Int {
        return pixels[indexOf(x, y)]
    }

    fun setPixel(x: Int, y: Int, color: Int) {
        pixels[indexOf(x, y)] = color
    }

    fun fill(color: Int) {
        pixels.fill(color)
    }

    fun copyPixels(): IntArray {
        return pixels.copyOf()
    }

    fun deepCopy(newId: String = id): PixelFrame {
        return PixelFrame(
            metadata = metadata.copy(id = newId),
            sourcePixels = pixels
        )
    }

    private fun indexOf(x: Int, y: Int): Int {
        require(x in 0 until width) {
            "Invalid x: $x"
        }

        require(y in 0 until height) {
            "Invalid y: $y"
        }

        return y * width + x
    }

    private val pixels: IntArray

    init {
        require(
            metadata.pixelCount <= Int.MAX_VALUE.toLong()

        ) {
            "像素过多"
        }
        val count = metadata.pixelCount.toInt()

        pixels = if (sourcePixels == null) {
            IntArray(count)
        } else {
            require(sourcePixels.size == count) {
                "目标 $count 像素, " +
                        "但是元数据只有 ${sourcePixels.size}"
            }

            sourcePixels.copyOf()
        }
    }


}