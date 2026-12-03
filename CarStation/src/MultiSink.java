import java.util.List;

public class MultiSink implements Sink {
    private List<Sink> sinks;

    public MultiSink(List<Sink> sinks) {
        this.sinks = sinks;
    }

    @Override
    public void write(String line) {
        for (Sink sink : sinks) {
            sink.write(line);
        }
    }
}
