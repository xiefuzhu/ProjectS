package cn.mc00

interface FrameProcessor  {
    val name: String
    var enabled : Boolean

    fun process(input: PixelFrame): PixelFrame
}