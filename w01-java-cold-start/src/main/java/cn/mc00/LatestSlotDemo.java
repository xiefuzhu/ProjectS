package cn.mc00;

import java.util.concurrent.atomic.AtomicInteger;

public class LatestSlotDemo {

    public static void main(String[] args)
            throws InterruptedException {
        AtomicInteger producedCount = new AtomicInteger(0);
        AtomicInteger consumedCount = new AtomicInteger(0);

        LatestSlot<String> slot = new LatestSlot<>();

        Thread producer = new Thread(() -> {
            // 生产者逻辑
            try {
                for (int i = 0; i < 300; i++) {
                    slot.offer("f" + i);
                    producedCount.incrementAndGet();
                    Thread.sleep(10);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } finally {
                slot.close();
            }

        }, "Producer");

        Thread consumer = new Thread(() -> {
            // 消费者逻辑
            try {
                while (true) {
                    //消费逻辑
                    String temp = "";
                    temp = slot.take();
                    if (temp == null) break;
                    consumedCount.incrementAndGet();
                    System.out.println(temp);
                    Thread.sleep(50);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

        }, "Consumer");

        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        int produced = producedCount.get();
        int consumed = consumedCount.get();
        int dropped = slot.getDroppedCount();
        int remaining = slot.getRemainingCount();

        boolean valid = produced == consumed + dropped + remaining;

        System.out.println("========== 统计结果 ==========");
        System.out.println("生产数量：" + produced);
        System.out.println("消费数量：" + consumed);
        System.out.println("丢帧数量：" + dropped);
        System.out.println("剩余数量：" + remaining);
        System.out.println("数据校验：" + valid);

        if (!valid) {
            throw new AssertionError("帧数量统计不一致");
        }

    }
}