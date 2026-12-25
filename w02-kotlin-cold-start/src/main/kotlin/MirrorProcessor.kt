package cn.mc00

class MirrorProcessor : FrameProcessor{
    override val name="MirrorProcessor"
    override var enabled=true

    override fun process(input: PixelFrame): PixelFrame {
        return PixelFrame(input.metadata,input.copyPixels().mirrorRows(input.width))
    }
}