import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;

public class PixelFrame {
    private final String id;
    private final int width;
    private final int height;
    private final int[] pixels;

    public PixelFrame(String id,int width, int height, int[] pixels) {
        if (width*height!=pixels.length){
            throw new IllegalArgumentException("像素不等于宽乘高");
        }
        this.id=id;
        this.width = width;
        this.height = height;
        this.pixels = pixels;
    }

    public int getWidth() {
        return width;
    }

    public String getId() {
        return id;
    }

    public int getHeight() {
        return height;
    }

    public int[] getPixels() {


        return pixels.clone();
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
