import java.io.FileWriter;
import java.io.IOException;

public class FileSink implements Sink {
    private String path;

    public FileSink(String path) {
        this.path = path;
    }

    @Override
    public void write(String line) {
        try (FileWriter writer = new FileWriter(path, true)) {
            writer.write(line + System.lineSeparator());
        } catch (IOException e) {
            System.out.println("Could not write to " + path + ": " + e.getMessage());
        }
    }
}
