import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LinesCarReader implements CarReader {
    private String path;
    private Stats stats;
    private Logger logger;

    public LinesCarReader(String path, Stats stats, Logger logger) {
        this.path = path;
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public List<Car> readCars() {
        List<Car> cars = new ArrayList<>();
        Scanner scanner;
        try {
            scanner = new Scanner(new File(path));
        } catch (FileNotFoundException e) {
            logger.error("File " + path + " does not exist, no cars to read");
            return cars;
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            stats.addTotal();
            try {
                Car car = parse(line);
                cars.add(car);
                logger.trace("Read " + car);
            } catch (InvalidCarException e) {
                logger.error("Car rejected: " + e.getMessage());
                stats.addRejected();
            }
        }
        scanner.close();
        return cars;
    }

    public Car parse(String line) throws InvalidCarException {
        String[] words = line.split("\\s+");
        String id = words[0];
        if (words.length != 5) {
            throw new InvalidCarException("car " + id + ": expected 5 fields, got " + words.length
                    + " (\"" + line + "\")");
        }
        int carId = readNumber(words[0], "id", id);
        CarType type = readType(words[1], id);
        Passengers passengers = readPassengers(words[2], id);
        boolean dining = readBoolean(words[3], id);
        int consumption = readNumber(words[4], "consumption", id);
        if (consumption < 0) {
            throw new InvalidCarException("car " + id + ": negative consumption " + consumption);
        }
        return new Car(carId, type, passengers, dining, consumption);
    }

    private int readNumber(String text, String field, String id) throws InvalidCarException {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new InvalidCarException("car " + id + ": " + field + " is not a number: " + text);
        }
    }

    private CarType readType(String text, String id) throws InvalidCarException {
        for (CarType type : CarType.values()) {
            if (type.name().equals(text)) {
                return type;
            }
        }
        throw new InvalidCarException("car " + id + ": unknown type " + text);
    }

    private Passengers readPassengers(String text, String id) throws InvalidCarException {
        if (text.equals("null")) {
            throw new InvalidCarException("car " + id + ": no passengers");
        }
        for (Passengers passengers : Passengers.values()) {
            if (passengers.name().equals(text)) {
                return passengers;
            }
        }
        throw new InvalidCarException("car " + id + ": unknown passengers " + text);
    }

    private boolean readBoolean(String text, String id) throws InvalidCarException {
        if (text.equals("true")) {
            return true;
        }
        if (text.equals("false")) {
            return false;
        }
        throw new InvalidCarException("car " + id + ": isDining must be true or false, got " + text);
    }
}
