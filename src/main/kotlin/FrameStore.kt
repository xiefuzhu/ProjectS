package cn.mc00

class FrameStore {
     private val frames=mutableListOf<PixelFrame>()
    private val index=mutableMapOf<String, PixelFrame>()
    fun add(frame: PixelFrame?): Boolean{
        val target = frame?:return false

        if (index.containsKey(frame.id))
        return false


        frames.add(target)
        index[target.id]=target
        return true;


    }
    val size:Int
        get() = frames.size

    fun foundById(id: String): PixelFrame? {

        return index[id]

    }

    fun removeById(id: String): Boolean{
        val target = index[id]?:return false
        val position=frames.indexOfFirst { it===target }

        check(position>=0){
            "FrameStore 中 id=$id 的数据不一致。"
        }
        frames.removeAt(position)
        index.remove(id)
        return true
    }

    fun snapshot(): List<PixelFrame>{
        return frames.toList()
    }
    fun sortedByTimestamp() : List<PixelFrame>{
        return frames.sortedBy {
            it.timestampNanos
        }
    }

    fun groupByResolution():
            Map<String, List<PixelFrame>>{
        return frames.groupBy {
            it.resolution
        }
    }

    fun summary(): String=
        when(size){
            0->"空"
            1->"单张图片"
            else->"多张图片"
        }


    val totalByteCount:Long
        get() = frames.sumOf {
            it.byteCount
        }

    fun clear(){
        frames.clear()
        index.clear()
    }



}