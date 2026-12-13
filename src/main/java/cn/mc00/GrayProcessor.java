package cn.mc00;

public class GrayProcessor implements FrameProcessor{
    private int toGray(int argb){
        int a=argb>>>24&0xff;
        int r=argb>>>16&0xff;
        int g=argb>>>8&0xff;
        int b=argb&0xff;
        int gray=(r *299+g*587+b*114+500)/1000;
        return (a<<24)|(gray<<16)|(gray<<8)|(gray);
    }
    @Override
    public String name() {
        return "GrayProcessor";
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
        int[] pixels = input.getArgb();
        for (int i = 0; i < pixels.length; i++) {
            pixels[i]=toGray(pixels[i]);
        }
        return new PixelFrame(input.getId(),input.getWidth(),input.getHeight(),pixels);
    }
}
