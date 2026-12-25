package cn.mc00;

public interface FrameProcessor {
    String name();
    boolean isEnabled();
    PixelFrame process(PixelFrame input) throws ProcessException;

}
