public class FailingProcessor implements FrameProcessor{
    private boolean enabled = true;


    @Override
    public String name() {
        return "";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public PixelFrame process(PixelFrame rawPixelFrame) throws ProcessException {
        return null;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }
}
