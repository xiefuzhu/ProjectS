package cn.mc00;

public class ProcessorRunner {
    public static void run(FrameProcessor frameProcessor,
                           PixelFrame inPutPixelFrame,
                           ProcessCallback processCallback
    ){
        long startTime =System.nanoTime();
        PixelFrame output;
        try {
            output= frameProcessor.process(inPutPixelFrame);
        } catch (ProcessException e) {
            processCallback.onError(frameProcessor.name(),e);
            return;
        }
        long endTime=System.nanoTime();
        long nanos=endTime-startTime;
        long micros=nanos/1000;
        double millis=nanos/1_000_000.0;
        processCallback.onSuccess(output, endTime - startTime);

    }
}
