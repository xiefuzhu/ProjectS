package cn.mc00;

import java.util.Random;

public class RandomFrameGenerator {
    private final int width;
    private final int height;
    private final Random random = new Random();
    private int frameId = 0;


    public RandomFrameGenerator(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("图片宽高异常");
        }
        this.width = width;
        this.height = height;
    }

    public PixelFrame nextFrame() {
        String id = "f" + frameId;
        frameId++;
        int[] argb = new int[width * height];
        for (int i = 0; i < argb.length; i++) {
            int a = 255;
            int r = random.nextInt(256);
            int g = random.nextInt(256);
            int b = random.nextInt(256);
            int pixel = (a << 24)
                    | (r << 16)
                    | (g << 8)
                    | (b);
            argb[i] = pixel;
        }

        return new PixelFrame(id, width, height, argb);

    }

}
