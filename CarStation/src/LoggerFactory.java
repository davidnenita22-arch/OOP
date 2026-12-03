import java.util.ArrayList;
import java.util.List;

public class LoggerFactory {
    private Config config;
    private LogLevel level;
    private Formatter formatter;
    private Sink sink;
    private List<String> warnings = new ArrayList<>();

    public LoggerFactory(Config config) throws ConfigException {
        this.config = config;
        this.level = readLevel();
        this.formatter = createFormatter();
        this.sink = createSink();

        Logger logger = create("LoggerFactory");
        for (String warning : warnings) {
            logger.warn(warning);
        }
    }

    public Logger create(String name) {
        return new Logger(name, level, formatter, sink);
    }

    private String read(String key, String defaultValue) {
        String value = config.get(key);
        if (value == null) {
            warnings.add(key + " is missing, using the default \"" + defaultValue + "\"");
            return defaultValue;
        }
        return value;
    }

    private LogLevel readLevel() throws ConfigException {
        String text = read("log.level", "INFO");
        for (LogLevel level : LogLevel.values()) {
            if (level.name().equals(text)) {
                return level;
            }
        }
        throw new ConfigException("log.level = " + text + " is not a log level");
    }

    private Formatter createFormatter() throws ConfigException {
        String format = read("log.format", "pattern");
        if (format.equals("pattern")) {
            return new PatternFormatter(read("log.pattern", "[%l] %n: %m"));
        } else if (format.equals("json") || format.equals("structured")) {
            return new JsonFormatter();
        }
        throw new ConfigException("log.format = " + format + " is not a known format");
    }

    private Sink createSink() throws ConfigException {
        String[] names = read("log.sinks", "console").split(",");
        List<Sink> sinks = new ArrayList<>();
        for (String name : names) {
            name = name.trim();
            if (name.equals("console")) {
                sinks.add(new ConsoleSink());
            } else if (name.equals("file")) {
                sinks.add(new FileSink(read("log.file", "app.log")));
            } else {
                throw new ConfigException("log.sinks: unknown sink \"" + name + "\"");
            }
        }
        if (sinks.size() == 1) {
            return sinks.get(0);
        }
        return new MultiSink(sinks);
    }
}
