import java.util.List;

public class Dispatcher {
    private List<CarStation> stations;
    private int serveEvery;
    private int carsAdded;
    private Logger logger;

    public Dispatcher(List<CarStation> stations, int serveEvery, Logger logger) {
        this.stations = stations;
        this.serveEvery = serveEvery;
        this.carsAdded = 0;
        this.logger = logger;
    }

    public void dispatch(Car car) throws NoStationException {
        CarStation station = findStation(car);
        station.addCar(car);
        carsAdded++;
        if (carsAdded % serveEvery == 0) {
            serveAll();
        }
    }

    private CarStation findStation(Car car) throws NoStationException {
        for (CarStation station : stations) {
            if (!station.canServe(car)) {
                continue;
            }
            if (station.isFull()) {
                logger.warn("Station " + station.getName() + " is full, trying the next one for car " + car.getId());
                continue;
            }
            return station;
        }
        throw new NoStationException("no station for " + car);
    }

    public void finish() {
        serveAll();
    }

    private void serveAll() {
        for (CarStation station : stations) {
            station.serveCars();
        }
    }
}
