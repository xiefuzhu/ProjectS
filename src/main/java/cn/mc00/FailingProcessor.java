package cn.mc00;

public class FailingProcessor implements FrameProcessor{
    @Override
    public String name() {
        return "FailingProcessor";
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    @Override
    public PixelFrame process(PixelFrame input) throws ProcessException {
        throw  new ProcessException("处理失败");
    }
}
