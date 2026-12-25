package cn.mc00;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

public class Main {

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService pool = Executors.newFixedThreadPool(2);
        AtomicInteger pixelFrameRandomIdGenerationAtomicInteger = new AtomicInteger(0);
        Callable<PixelFrame> task=()->{
            long start =System.currentTimeMillis();
            PixelFrame random1= PixelFrame.randomFrame("random "+pixelFrameRandomIdGenerationAtomicInteger.addAndGet(1),640,480);
            FrameProcessor grayProcessor=new GrayProcessor();
            List<FrameProcessor> processorList=new ArrayList<>();
            processorList.add(grayProcessor);
            ProcessorChain processorChain =new ProcessorChain(processorList);
            PixelFrame processedFrame= processorChain.process(random1);
//            Thread.sleep(200);
            long stop=System.currentTimeMillis();
            System.out.println(Thread.currentThread().getName());
            System.out.println("cost time: "+(stop-start)+"ms");
            System.out.println(processedFrame.getId());
            return processedFrame;
        };
        List<Future<PixelFrame>> randomPixelFrameList=new ArrayList<>();
        for (int i = 0; i < 5; i++) {

            randomPixelFrameList.add(pool.submit(task));
        }

        List<PixelFrame> pixelFramesList=new ArrayList<>();
        for(Future<PixelFrame> temp :randomPixelFrameList){
            pixelFramesList.add(temp.get());
        }
        pixelFramesList.forEach(new Consumer<PixelFrame>() {
            @Override
            public void accept(PixelFrame pixelFrame) {
                System.out.println(pixelFrame.getId());
            }
        });

        Future<?> cancelFuture =pool.submit(()->
        {
            System.out.println(Thread.currentThread().getName());
            System.out.println("任务开始");
            try {
                Thread.sleep(2000);
                System.out.println("任务完成");
            } catch (InterruptedException e) {
                System.out.println("被打断");
                Thread.currentThread().interrupt();
            }
        });
        Thread.sleep(300);


        cancelFuture.cancel(true);
        pool.shutdown();
        if(pool.awaitTermination(5, TimeUnit.SECONDS))pool.shutdownNow();





    }
}