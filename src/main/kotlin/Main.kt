package cn.mc00;

//TIP 要<b>运行</b>代码，请按 <shortcut actionId="Run"/> 或
// 点击装订区域中的 <icon src="AllIcons.Actions.Execute"/> 图标。
fun main() {
    val metadata = FrameMetadata(
        id = "f1",
        width = 4,
        height = 3,
        timestampNanos = 100L
    )

    val frame = PixelFrame(metadata)

    val red = Argb.pack(255, 255, 0, 0)

    frame.setPixel(2, 1, red)

    check(frame.getPixel(2, 1) == red)
    check(frame.getPixel(0, 0) == 0)

    check(frame.width == 4)
    check(frame.height == 3)
    check(frame.pixelCount == 12)
    check(frame.byteCount == 48L)

    println(frame.copyPixels().contentToString())

    println("PixelFrame passed")
}