public class GrayProcessor implements FrameProcessor {
    private boolean enabled = true;

    @Override
    public String name() {
        return "GrayProcessor";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public PixelFrame process(PixelFrame rawPixelFrame) throws ProcessException {
        int[] argbS = rawPixelFrame.getPixels();
        for (int i = 0; i < argbS.length; i++) {
            argbS[i]=toGray(argbS[i]);
        }


        return new PixelFrame(rawPixelFrame.getId(),rawPixelFrame.getWidth(),rawPixelFrame.getHeight(),argbS);
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }


    private int toGray(int argb) {
        int a = argb >>> 24 & 0xFF;
        int r = argb >>> 16 & 0xFF;
        int g = argb >>> 8 & 0xFF;
        int b = argb & 0xFF;
        int gray=(r*299+g*587+b*114+500)/1000;
        return (a<<24)|(gray<<16)|(gray<<8)|(gray);
    }
}
