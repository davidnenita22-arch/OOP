import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class JsonFormatter implements Formatter {

    @Override
    public String format(LogLevel level, String name, String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        return "{\"time\": \"" + time + "\", "
                + "\"level\": \"" + level.name() + "\", "
                + "\"logger\": \"" + escape(name) + "\", "
                + "\"message\": \"" + escape(message) + "\"}";
    }

    private String escape(String text) {
        text = text.replace("\\", "\\\\");
        text = text.replace("\"", "\\\"");
        return text;
    }
}
