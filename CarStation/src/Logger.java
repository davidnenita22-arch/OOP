public class Logger {
    private String name;
    private LogLevel level;
    private Formatter formatter;
    private Sink sink;

    public Logger(String name, LogLevel level, Formatter formatter, Sink sink) {
        this.name = name;
        this.level = level;
        this.formatter = formatter;
        this.sink = sink;
    }

    public void log(LogLevel msgLevel, String message) {
        if (msgLevel.ordinal() < level.ordinal()) {
            return;
        }
        String line = formatter.format(msgLevel, name, message);
        sink.write(line);
    }

    public void trace(String message) { log(LogLevel.TRACE, message); }
    public void info(String message) { log(LogLevel.INFO, message); }
    public void warn(String message) { log(LogLevel.WARN, message); }
    public void error(String message) { log(LogLevel.ERROR, message); }
}
