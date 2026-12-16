package cn.mc00;

public class LatestSlotTest {

    public static void main(String[] args)
            throws InterruptedException {

        LatestSlot<String> slot = new LatestSlot<>();

        check(slot.getRemainingCount() == 0,
                "初始槽位为空");

        slot.offer("f0");

        check(slot.getRemainingCount() == 1,
                "第一帧成功放入");

        check(slot.getDroppedCount() == 0,
                "第一帧不应该产生丢帧");

        slot.offer("f1");
        slot.offer("f2");

        check(slot.getDroppedCount() == 2,
                "连续覆盖产生两次丢帧");

        check("f2".equals(slot.take()),
                "取出的是最新帧 f2");

        check(slot.getRemainingCount() == 0,
                "取走后槽位为空");

        slot.offer("f3");
        slot.close();

        check("f3".equals(slot.take()),
                "关闭后仍能取出最后一帧");

        check(slot.take() == null,
                "关闭且无帧时返回 null");

        check(slot.getDroppedCount() == 2,
                "最终丢帧统计正确");

        System.out.println("全部测试通过");
    }

    private static void check(
            boolean condition, String message) {

        if (!condition) {
            throw new AssertionError(
                    "测试失败：" + message);
        }

        System.out.println("测试通过：" + message);
    }
}