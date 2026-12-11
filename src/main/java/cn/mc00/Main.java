package cn.mc00;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

//        Frame f1=new Frame("f1",256,256,7891);
//        Frame f2=new Frame("f2",256,256,7890);
//        Frame f3=new Frame("f3",256,256,7893);
//        FrameStore store=new FrameStore();
//        store.add(f1);
//        store.add(f2);
//        store.add(f3);
//        store.add((new Frame("f1",1,1,1)));
//        Frame result =store.findById("f91");
//        if(result== null){
//            System.out.println("没找到");
//        }else {
//            System.out.println(result);
//        }
//        store.removeById("f1");
//        System.out.println(store.frames.size());
//        store.sortedByTimestamp();
//        for (int i=0;i<store.index.size();i++) {
//            System.out.println(store.frames.get(i));
//    }
        int[] colors1= {0xFFFF0000,0xFF00FF00,0xFF0000FF,0xFFFF0000,0xFF00FF00,0xFF0000FF,0xFFFFFFFF};
        try{
            PixelFrame p1=new PixelFrame("p1",4,2,colors1);
            System.out.println("成功创建p1");}
        catch (IllegalArgumentException e){
            System.out.println("创建p1失败,数量不对");
        }
        int[] colors2= {0xFFFF0000,0xFF00FF00,0xFF0000FF,0xFFFF0000,0xFF00FF00,0xFF0000FF,0xFFFFFFFF,0x00000000};

        PixelFrame p2=new PixelFrame("mirror-test",4,2,colors2);
        System.out.println("成功创建p2");

        MirrorProcessor mirror = new MirrorProcessor();
        try {
            PixelFrame output = mirror.process(p2);
            for (int pixel : output.getArgb()) {
                System.out.printf("%08X ", pixel);
                System.out.println();
            }
        } catch (ProcessException e) {
            System.out.println("镜像处理失败");
        }
        int[] colors = {
                0xFFFF0000,
                0x800000FF
        };

        PixelFrame input = new PixelFrame("gray-test", 2, 1, colors);

        GrayProcessor gray = new GrayProcessor();

        try {
            PixelFrame output = gray.process(input);

            for (int pixel : output.getArgb()) {
                System.out.printf("0x%08X%n", pixel);
            }

        } catch (ProcessException e) {
            System.out.println("灰度处理失败：" + e.getMessage());
        }
        int[] snapshot = input.getArgb();
        try {
            PixelFrame output = mirror.process(input);

        } catch (ProcessException e) {
            System.out.println("镜像处理失败");
        } try {
            PixelFrame output = mirror.process(input);

        } catch (ProcessException e) {
            System.out.println("镜像处理失败");
        }System.out.println(
                Arrays.equals(input.getArgb(), snapshot)
        );
        TestCallback callback1 = new TestCallback();

        ProcessorRunner.run(
                new GrayProcessor(),
                input,
                callback1
        );

        System.out.println("成功次数：" + callback1.successCount);
        System.out.println("失败次数：" + callback1.errorCount);




    }
    static class TestCallback implements ProcessCallback {

        int successCount = 0;
        int errorCount = 0;

        @Override
        public void onSuccess(PixelFrame output, long costNanos) {
            successCount++;
            System.out.println("处理成功，耗时：" + costNanos + "ns");
        }

        @Override
        public void onError(String processorName, Exception error) {
            errorCount++;
            System.out.println("处理失败：" + processorName);
            System.out.println("原因：" + error.getMessage());
        }
    }
}