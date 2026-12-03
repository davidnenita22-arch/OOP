import java.util.ArrayList;
import java.util.List;

public class StationFactory {
    private Stats stats;
    private LoggerFactory loggerFactory;

    public StationFactory(Stats stats, LoggerFactory loggerFactory) {
        this.stats = stats;
        this.loggerFactory = loggerFactory;
    }

    public List<CarStation> createAll(Config config, Logger logger) {
        List<CarStation> stations = new ArrayList<>();
        for (String key : config.getKeysStartingWith("station.")) {
            String name = key.substring("station.".length());
            try {
                stations.add(create(name, config.get(key)));
            } catch (ConfigException e) {
                logger.error("Broken station line: " + e.getMessage());
            }
        }
        return stations;
    }

    public CarStation create(String name, String value) throws ConfigException {
        String[] words = value.trim().split("\\s+");
        if (words.length < 3 || words.length > 4) {
            throw new ConfigException("station." + name + ": expected \"fuel restaurant queue [capacity]\", got \""
                    + value + "\"");
        }
        Logger logger = loggerFactory.create(name);
        Refuelable fuel = createFuel(name, words[0], logger);
        Dineable dining = createDining(name, words[1], logger);

        int capacity = 0;
        if (words.length == 4) {
            try {
                capacity = Integer.parseInt(words[3]);
            } catch (NumberFormatException e) {
                throw new ConfigException("station." + name + ": capacity is not a number: " + words[3]);
            }
        }
        Queue<Car> queue = createQueue(name, words[2], capacity);

        logger.info("Station " + name + " built: fuel " + words[0] + ", restaurant " + words[1]
                + ", queue " + words[2] + (capacity > 0 ? " " + capacity : ""));
        return new CarStation(name, queue, fuel, dining, stats, logger);
    }

    private Refuelable createFuel(String name, String text, Logger logger) throws ConfigException {
        if (text.equals("ELECTRIC")) {
            return new ElectricStation(stats, logger);
        } else if (text.equals("GAS")) {
            return new GasStation(stats, logger);
        }
        throw new ConfigException("station." + name + ": unknown fuel " + text);
    }

    private Dineable createDining(String name, String text, Logger logger) throws ConfigException {
        if (text.equals("PEOPLE")) {
            return new PeopleDinner(stats, logger);
        } else if (text.equals("ROBOTS")) {
            return new RobotDinner(stats, logger);
        } else if (text.equals("NONE")) {
            return new NoDining();
        }
        throw new ConfigException("station." + name + ": unknown restaurant " + text);
    }

    private Queue<Car> createQueue(String name, String text, int capacity) throws ConfigException {
        if (text.equals("linked")) {
            return new LinkedQueue<>();
        }
        if (text.equals("circular") || text.equals("array")) {
            if (capacity <= 0) {
                throw new ConfigException("station." + name + ": a " + text + " queue needs a capacity bigger than 0");
            }
            if (text.equals("circular")) {
                return new CircularQueue<>(capacity);
            }
            return new ArrayQueue<>(capacity);
        }
        throw new ConfigException("station." + name + ": unknown queue type " + text);
    }
}
