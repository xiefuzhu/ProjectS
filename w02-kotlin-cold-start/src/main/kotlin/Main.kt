package cn.mc00

fun main() {
    val red = 0xFFFF0000.toInt()
    val gray = 0xFF4C4C4C.toInt()

    //生成基础颜色

    val frame = PixelFrame(
        FrameMetadata("test", 4, 2, System.nanoTime()),
        intArrayOf(
            red, 0, 0, 0,
            0, red, 0, 0
        )
    )
    //生成基础帧



    val invertProcessor
    //生成处理器


}