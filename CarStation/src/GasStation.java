public class GasStation implements Refuelable {
    private Stats stats;
    private Logger logger;

    public GasStation(Stats stats, Logger logger) {
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public boolean accepts(CarType type) {
        return type == CarType.GAS;
    }

    @Override
    public void refuel(Car car) {
        logger.trace("Refueling gas car " + car.getId() + " with " + car.getConsumption() + " liters");
        stats.addGas(car.getConsumption());
    }
}
