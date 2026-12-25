package cn.mc00

class GrayProcessor : FrameProcessor{
    override val name="GrayProcessor"
    override var enabled=true

    override fun process(input: PixelFrame): PixelFrame {
        val colors=input.copyPixels()
        for (i in colors.indices) {
            colors[i]=colors[i].toGray()
        }
        return PixelFrame(input.metadata,colors)


    }
}