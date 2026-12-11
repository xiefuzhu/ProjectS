package cn.mc00;

public class PixelFrame {
    private final String id;
    private final int width;
    private final int height;
    private final int[] rgba;

    public PixelFrame(String id, int width, int height, int[] rgba) {
        if (rgba.length!=(long)width*height)
            throw new IllegalArgumentException("图片像素不等于宽乘长");
        this.id = id;
        this.width = width;
        this.height = height;
        this.rgba = rgba.clone();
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
}
