package cn.mc00;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 准备输入图像：两个不同颜色的像素
        PixelFrame input = new PixelFrame(
                "test-001",
                2,
                1,
                new int[]{
                        0xFFFF0000,  // 红色
                        0xFF0000FF   // 蓝色
                }
        );

        GrayProcessor gray = new GrayProcessor();
        MirrorProcessor mirror = new MirrorProcessor();

        // 创建处理链
        ProcessorChain chain = new ProcessorChain(
                Arrays.asList(gray, mirror)
        );

        // ========== 测试 1：灰度 + 镜像 ==========
        System.out.println("\n========== 测试 1 ==========");

        ProcessorRunner.run(
                chain,
                input,
                new ConsoleCallback("灰度 + 镜像")
        );

        // ========== 测试 2：禁用镜像 ==========
        System.out.println("\n========== 测试 2 ==========");

        mirror.setEnabled(false);

        ProcessorRunner.run(
                chain,
                input,
                new ConsoleCallback("仅灰度")
        );

        // ========== 测试 3：加入故障处理器 ==========
        System.out.println("\n========== 测试 3 ==========");

        FailingProcessor failingProcessor = new FailingProcessor(true);

        // 注意：重新创建处理链
        // 因为 ProcessorChain 构造器使用了集合浅拷贝
        ProcessorChain failingChain = new ProcessorChain(
                Arrays.asList(gray, mirror, failingProcessor)
        );

        ProcessorRunner.run(
                failingChain,
                input,
                new ConsoleCallback("异常传播测试")
        );
    }

    // 测试回调
    static class ConsoleCallback implements ProcessCallback {

        private final String testName;

        public ConsoleCallback(String testName) {
            this.testName = testName;
        }

        @Override
        public void onSuccess(PixelFrame output, long costNanos) {
            System.out.println("[" + testName + "] 执行成功");

            System.out.println("输出 ID：" + output.getId());
            System.out.println("输出像素：" +
                    Arrays.toString(output.getArgb()));

            System.out.println("耗时：" + costNanos + " ns");
        }

        @Override
        public void onError(String processorName, Exception error) {
            System.out.println("[" + testName + "] 执行失败");

            System.out.println("执行组件：" + processorName);
            System.out.println("错误信息：" + error.getMessage());

            if (error.getCause() != null) {
                System.out.println("原始异常：" +
                        error.getCause().getMessage());
            }
        }
    }
}