public class MirrorProcessor implements FrameProcessor {
    private boolean enabled = true;

    @Override
    public String name() {
        return "MirrorProcessor";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public PixelFrame process(PixelFrame rawPixelFrame) throws ProcessException {
        int[] argbS = rawPixelFrame.getPixels();
        int width = rawPixelFrame.getWidth();
        int height = rawPixelFrame.getHeight();

        for (int y = 0; y < height; y++) {
            int rowStart = y * width;

            for (int x = 0; x < width / 2; x++) {
                int leftIndex = rowStart + x;
                int rightIndex = rowStart + (width - 1 - x);

                int temp = argbS[leftIndex];
                argbS[leftIndex] = argbS[rightIndex];
                argbS[rightIndex] = temp;
            }
        }


        return new PixelFrame(rawPixelFrame.getId(), rawPixelFrame.getWidth(), rawPixelFrame.getHeight(), argbS);
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
