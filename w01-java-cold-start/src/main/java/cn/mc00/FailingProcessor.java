package cn.mc00;

public class FailingProcessor implements FrameProcessor {

    private boolean enabled = true;
    private final boolean alwaysFail;

    public FailingProcessor(boolean alwaysFail) {
        this.alwaysFail = alwaysFail;
    }

    @Override
    public String name() {
        return "FailingProcessor";
    }

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public PixelFrame process(PixelFrame input) throws ProcessException {
        if (alwaysFail) {
            throw new ProcessException("模拟处理失败",null);
        }
        return input;
    }
}