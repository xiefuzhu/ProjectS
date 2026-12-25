package cn.mc00;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class FrameSimulator {

    private static volatile boolean slowMode = false;

    public static void main(String[] args) throws InterruptedException {
        ScheduledExecutorService virtualCamera = Executors.newSingleThreadScheduledExecutor();
        //virtualCamera 的生产者线程
        ScheduledExecutorService statistics =
                Executors.newSingleThreadScheduledExecutor();


        RandomFrameGenerator randomFrameGenerator = new RandomFrameGenerator(64, 48);
        LatestSlot<PixelFrame> pixelFrameLatestSlot = new LatestSlot<>();
        AtomicInteger input = new AtomicInteger(0);
        AtomicInteger processed = new AtomicInteger(0);
        AtomicInteger latencySumMicros = new AtomicInteger(0);
        Thread worker = getThread(pixelFrameLatestSlot, processed);


        virtualCamera.scheduleAtFixedRate(
                new Runnable() {
                    @Override
                    public void run() {
                        PixelFrame randomGeneratedPixelFrame = randomFrameGenerator.nextFrame();
                        pixelFrameLatestSlot.offer(randomGeneratedPixelFrame);
                        input.incrementAndGet();

                        System.out.println(
                                "图片id=" + randomGeneratedPixelFrame.getId()
                                        + "生产数量= " + input.get()
                                        + "丢帧数量= " + pixelFrameLatestSlot.getDroppedCount()
                        );
                    }
                }
                , 0
                , 33
                , TimeUnit.MILLISECONDS);
        statistics.scheduleAtFixedRate(
                new Runnable() {

                    private int lastInput = 0;
                    private int lastProcessed = 0;
                    private int lastLatencyMicros = 0;

                    @Override
                    public void run() {

                        // 获取当前累计数据
                        int currentInput = input.get();

                        int currentProcessed;
                        int currentLatencyMicros;

                        synchronized (processed) {
                            currentProcessed = processed.get();
                            currentLatencyMicros = latencySumMicros.get();
                        }

                        // 计算最近一秒的增量
                        int inputFps = currentInput - lastInput;

                        int processedFps =
                                currentProcessed - lastProcessed;

                        int latencyMicros =
                                currentLatencyMicros - lastLatencyMicros;

                        // 计算平均延迟，防止除以0
                        double avgLatency = processedFps == 0
                                ? 0.0
                                : latencyMicros / 1000.0 / processedFps;

                        // 打印统计数据
                        System.out.printf(
                                "input=%d/s processed=%d/s dropped=%d avgLatency=%.2fms%n",
                                inputFps,
                                processedFps,
                                pixelFrameLatestSlot.getDroppedCount(),
                                avgLatency
                        );

                        // 保存数据，供下一秒使用
                        lastInput = currentInput;
                        lastProcessed = currentProcessed;
                        lastLatencyMicros = currentLatencyMicros;
                    }
                },
                1,
                1,
                TimeUnit.SECONDS
        );

        //主线程


        try {
            System.out.println("开启正常模式");

            Thread.sleep(5000);

            slowMode = true;

            System.out.println("开启慢速模式");

            Thread.sleep(5000);

            virtualCamera.shutdown();

            boolean terminated =
                    virtualCamera.awaitTermination(2, TimeUnit.SECONDS);

            if (!terminated) {
                throw new IllegalStateException("虚拟相机线程未按时停止");
            }

        } finally {

            if (!virtualCamera.isTerminated()) {
                virtualCamera.shutdownNow();
            }

            statistics.shutdown();

            pixelFrameLatestSlot.close();
        }

        worker.join();

        if (!statistics.awaitTermination(2, TimeUnit.SECONDS)) {
            statistics.shutdownNow();
        }


        int totalInput = input.get();

        int totalProcessed = processed.get();

        int totalDropped = pixelFrameLatestSlot.getDroppedCount();

        PixelFrame lastFrame = pixelFrameLatestSlot.take();

        int remaining = lastFrame == null ? 0 : 1;

        System.out.println("模拟摄像头已停止");

        System.out.println("生产总数=" + totalInput);

        System.out.println("处理总数=" + totalProcessed);

        System.out.println("丢帧总数=" + totalDropped);

        System.out.println("停止时剩余帧数=" + remaining);

        if (lastFrame != null) {
            System.out.println("最后一帧ID=" + lastFrame.getId());
        }

        System.out.println(
                "数据是否正确="
                        + (totalInput == totalDropped + remaining + totalProcessed)
        );


    }

    private static Thread getThread(LatestSlot<PixelFrame> pixelFrameLatestSlot, AtomicInteger processed) {
        AtomicInteger latencySumMicros = new AtomicInteger(0);
        ProcessorChain processorChain = new ProcessorChain(
                List.of(
                        new GrayProcessor(),
                        new MirrorProcessor()
                )
        );


        Thread worker = new Thread(
                new Runnable() {
                    @Override
                    public void run() {
                        System.out.println("消费者开始工作");

                        try {
                            while (true) {

                                PixelFrame pixelFrame = pixelFrameLatestSlot.take();

                                if (pixelFrame == null) {
                                    break;
                                }

                                // 执行灰度和镜像处理
                                processorChain.process(pixelFrame);

                                // 模拟性能下降
                                if (slowMode) {
                                    Thread.sleep(50);
                                }

                                // 计算当前帧的总延迟
                                long latencyNanos =
                                        System.nanoTime() - pixelFrame.getTimestampNanos();

                                int latencyMicros = (int) (latencyNanos / 1000);

                                // 累计处理数量和延迟
                                synchronized (processed) {
                                    processed.incrementAndGet();
                                    latencySumMicros.addAndGet(latencyMicros);
                                }
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();

                        } catch (ProcessException e) {
                            throw new IllegalArgumentException("图像处理失败", e);

                        }
                        System.out.println("消费者线程已结束");
                    }
                },
                "FrameWorker"
        );
        worker.start();
        return worker;
    }
}
