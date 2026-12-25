package cn.mc00

sealed interface ProcessResult {
    data class Success(
        val frame: PixelFrame

    ): ProcessResult

    data class Failure(
        val processorName: String,
        val cause: Exception
    ): ProcessResult
}