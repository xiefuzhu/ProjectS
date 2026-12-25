import java.util.Objects;

public class Frame {
    private final String id;
    private final int width;
    private final int height;
    private final long timestampNanos;

    public Frame(String id, int width, int height, long timestampNanos) {

        this.id = id;
        this.width = width;
        this.height = height;
        this.timestampNanos = timestampNanos;
    }

    public String getId() {
        return id;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public long getTimestampNanos() {
        return timestampNanos;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Frame frame)) return false;
        return width == frame.width && height == frame.height && timestampNanos == frame.timestampNanos && Objects.equals(id, frame.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, width, height, timestampNanos);
    }

    @Override
    public String toString() {
        return "Frame{" +
                "id='" + id + '\'' +
                ", width=" + width +
                ", height=" + height +
                ", timestampNanos=" + timestampNanos +
                '}';
    }
}
