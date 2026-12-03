public class PeopleDinner implements Dineable {
    private Stats stats;
    private Logger logger;

    public PeopleDinner(Stats stats, Logger logger) {
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public boolean accepts(Passengers passengers) {
        return passengers == Passengers.PEOPLE;
    }

    @Override
    public void serveDinner(Car car) {
        logger.trace("Serving dinner to people in car " + car.getId());
        stats.addPeopleDinner();
    }
}
