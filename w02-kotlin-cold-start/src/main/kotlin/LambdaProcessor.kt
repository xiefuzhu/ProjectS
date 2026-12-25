package cn.mc00

class LambdaProcessor(
    override val name: String,
    private val op: PixelOp

) : FrameProcessor {
    override var enabled = true

    override fun process(input: PixelFrame): PixelFrame {

        val temp = input.copyPixels().mapPixels(op)
        val newPixelFrame = PixelFrame(input.metadata, temp)
        return newPixelFrame
    }


}