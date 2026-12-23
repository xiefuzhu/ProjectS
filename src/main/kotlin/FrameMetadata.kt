package cn.mc00

data class FrameMetadata(
    val id: String,
    val width: Int,
    val height: Int,
    val timestampNanos: Long
) {
    init {
        require(id.isNotBlank()) {
            "Frame id cannot be blank"
        }

        require(width > 0) {
            "width mast be positive"
        }

        require(height > 0) {
            "height mast be positive"
        }
    }

    val resolution: String
        get() = "${width}x$height";

    val pixelCount: Long
        get() = width.toLong() * height;

    val aspectRatio: Double
        get() = width.toDouble() / height;
}
