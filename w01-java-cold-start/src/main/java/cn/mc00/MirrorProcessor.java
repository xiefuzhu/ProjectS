package cn.mc00;

public class MirrorProcessor implements FrameProcessor {
    @Override
    public String name() {
        return "MirrorProcessor";
    }
    private  boolean enabled=true;

    @Override
    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    @Override
    public PixelFrame process(PixelFrame input) throws ProcessException {
        int[] temp=input.getArgb();
        int [] out=new int[input.getHeight()*input.getWidth()];
        for (int y = 0; y < input.getHeight(); y++) {
            for (int x = 0; x < input.getWidth(); x++) {
                int sourceIndex = y * input.getWidth() + (input.getWidth() - 1 - x);
                int targetIndex = y * input.getWidth() + x;
                out[targetIndex] = temp[sourceIndex];
            }
        }
        return new PixelFrame(input.getId(),input.getWidth(),input.getHeight(),out);
    }
}
