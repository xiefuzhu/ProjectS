
package cn.mc00

class ProcessorChain(processors: List<FrameProcessor>) {
    private val processors=processors.toList()

    fun run(input: PixelFrame): ProcessResult{
        var current =input



        for (processor in processors) {
            if (!processor.enabled)continue

            try {
                current=processor.process(current)
            }catch (e: Exception){
                return ProcessResult.Failure(processor.name,e)
            }
        }
        return ProcessResult.Success(current)
    }
}