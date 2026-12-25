package cn.mc00;

import java.util.Random;

public class PixelFrame {
    private final String id;
    private final int width;
    private final int height;
    private final int[] rgba;
    private final long timestampNanos;

    public PixelFrame(String id, int width, int height, int[] rgba) {
        if (rgba.length != (long) width * height)
            throw new IllegalArgumentException("图片像素不等于宽乘长");
        this.id = id;
        this.width = width;
        this.height = height;
        this.rgba = rgba.clone();
        this.timestampNanos = System.nanoTime();
        ;

    }

    public String getId() {
        return id;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int[] getArgb() {
        return rgba.clone();
    }

    public long getTimestampNanos() {
        return timestampNanos;
    }

    public static PixelFrame randomFrame(String id, int width, int height) {
        Random random = new Random();
        int[] Arabs = new int[height * width];
        for (int i = 0; i < Arabs.length; i++) {
            int r = random.nextInt(0, 256);
            int g = random.nextInt(0, 256);
            int b = random.nextInt(0, 256);
            int color = (0xff << 24) | (r << 16) | (g << 8) | b;
            Arabs[i] = color;
        }
        return new PixelFrame(id, width, height, Arabs);

    }


}
