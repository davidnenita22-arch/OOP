import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class PatternFormatter implements Formatter {
    private String pattern;

    public PatternFormatter(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public String format(LogLevel level, String name, String message) {
        String time = LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss"));
        String result = "";

        for (int i = 0; i < pattern.length(); i++) {
            char current = pattern.charAt(i);
            if (current == '%' && i + 1 < pattern.length()) {
                char next = pattern.charAt(i + 1);
                if (next == 't') {
                    result = result + time;
                    i++;
                    continue;
                } else if (next == 'l') {
                    result = result + level.name();
                    i++;
                    continue;
                } else if (next == 'n') {
                    result = result + name;
                    i++;
                    continue;
                } else if (next == 'm') {
                    result = result + message;
                    i++;
                    continue;
                }
            }
            result = result + current;
        }
        return result;
    }
}
