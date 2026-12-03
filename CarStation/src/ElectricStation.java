public class ElectricStation implements Refuelable {
    private Stats stats;
    private Logger logger;

    public ElectricStation(Stats stats, Logger logger) {
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public boolean accepts(CarType type) {
        return type == CarType.ELECTRIC;
    }

    @Override
    public void refuel(Car car) {
        logger.trace("Refueling electric car " + car.getId() + " with " + car.getConsumption() + " kWh");
        stats.addElectric(car.getConsumption());
    }
}
