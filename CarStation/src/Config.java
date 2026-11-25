import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Config {
    private Map<String, String> values = new LinkedHashMap<>();

    public static Config load(String path) throws FileNotFoundException {
        Config config = new Config();
        Scanner scanner = new Scanner(new File(path));
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty() || line.startsWith("#")) {
                continue;
            }
            int equals = line.indexOf('=');
            if (equals == -1) {
                continue;
            }
            String key = line.substring(0, equals).trim();
            String value = line.substring(equals + 1).trim();
            config.values.put(key, value);
        }
        scanner.close();
        return config;
    }

    public String get(String key) {
        return values.get(key);
    }

    public String getOr(String key, String defaultValue) {
        String value = values.get(key);
        if (value == null) {
            return defaultValue;
        }
        return value;
    }

    public List<String> getKeysStartingWith(String prefix) {
        List<String> keys = new ArrayList<>();
        for (String key : values.keySet()) {
            if (key.startsWith(prefix)) {
                keys.add(key);
            }
        }
        return keys;
    }
}
