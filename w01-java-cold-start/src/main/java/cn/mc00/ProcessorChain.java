package cn.mc00;

import java.util.ArrayList;
import java.util.List;

public class ProcessorChain implements FrameProcessor{
    private final List<FrameProcessor> processorsListChain;

    public ProcessorChain(List<FrameProcessor> processorsListChain) {
        this.processorsListChain = new ArrayList<>(processorsListChain) ;
    }

    @Override
    public String name() {
        return "chain";
    }

//    @Override
//    public boolean isEnabled() {
//        if (processorsListChain.isEmpty()) return false;
////        processorsListChain.forEach(new Consumer<FrameProcessor>() {
////            @Override
////            public void accept(FrameProcessor frameProcessor) {
////                if (frameProcessor.isEnabled()==true) temp++;
////            }
////        });
//        for(FrameProcessor ft:processorsListChain){
//            if (ft.isEnabled())return true;
//        }
//        return false;
//    }
@Override
public boolean isEnabled() {
    return !processorsListChain.isEmpty();
}

    @Override
    public PixelFrame process(PixelFrame input) throws ProcessException {
        PixelFrame temp=input;
        for(FrameProcessor frameProcessor:processorsListChain){
            if(frameProcessor.isEnabled()) {
                try{
                temp = frameProcessor.process(temp);} catch (ProcessException e) {
                    throw new ProcessException(
                            "处理器" +frameProcessor.name() +
                            "处理失败," +
                            "错误消息:",e
                    );
                }
            }

        }
        return temp;
    }
}
