public interface FrameProcessor {
    String name();
    boolean isEnabled();
    PixelFrame process(PixelFrame rawPixelFrame) throws ProcessException;
}
