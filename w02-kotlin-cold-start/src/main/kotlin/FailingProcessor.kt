package cn.mc00

class FailingProcessor: FrameProcessor {
    override val name="FailingProcessor"
    override var enabled=true

    override fun process(input: PixelFrame): PixelFrame {
        throw IllegalStateException("这只是一个测试故障,手动触发")
    }

}