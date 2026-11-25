import java.io.FileNotFoundException;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        String configPath = "stations-good.conf";
        if (args.length > 0) {
            configPath = args[0];
        }

        Config config;
        LoggerFactory loggerFactory;
        try {
            config = Config.load(configPath);
            loggerFactory = new LoggerFactory(config);
        } catch (FileNotFoundException e) {
            System.out.println("ERROR: config file " + configPath + " does not exist");
            System.exit(1);
            return;
        } catch (ConfigException e) {
            System.out.println("ERROR in " + configPath + ": " + e.getMessage());
            System.exit(1);
            return;
        }

        Logger logger = loggerFactory.create("Main");
        Stats stats = new Stats();

        StationFactory stationFactory = new StationFactory(stats, loggerFactory);
        List<CarStation> stations = stationFactory.createAll(config, logger);
        int serveEvery = readServeEvery(config, logger);
        Dispatcher dispatcher = new Dispatcher(stations, serveEvery, loggerFactory.create("Dispatcher"));

        CarReader reader = createReader(config, stats, loggerFactory);
        List<Car> cars = reader.readCars();

        for (Car car : cars) {
            try {
                dispatcher.dispatch(car);
            } catch (NoStationException e) {
                logger.error("Car not served: " + e.getMessage());
                stats.addUnserved();
            }
        }
        dispatcher.finish();

        logger.info("Stats: " + stats.toJson());
        logger.info("Result: " + stats.getSummary());
    }

    private static int readServeEvery(Config config, Logger logger) {
        String text = config.getOr("serve.every", "5");
        try {
            int value = Integer.parseInt(text);
            if (value > 0) {
                return value;
            }
        } catch (NumberFormatException e) {
        }
        logger.warn("serve.every = " + text + " is not a positive number, using 5");
        return 5;
    }

    private static CarReader createReader(Config config, Stats stats, LoggerFactory loggerFactory) {
        String input = config.getOr("input", "cars.txt");
        return new LinesCarReader(input, stats, loggerFactory.create("Reader"));
    }
}
