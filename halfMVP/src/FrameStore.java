import java.util.List;
import java.util.Map;

public class FrameStore {
    private final List<Frame> frames;
    private final Map<String, Frame> index;

    public FrameStore(List<Frame> frames, Map<String, Frame> index) {
        this.frames = frames;
        this.index = index;
    }

    public boolean add(Frame frame) {
        if (!frames.contains(frame)) {

            frames.add(frame);
            return true;
        }
        return false;

    }

    

}
