public class RobotDinner implements Dineable {
    private Stats stats;
    private Logger logger;

    public RobotDinner(Stats stats, Logger logger) {
        this.stats = stats;
        this.logger = logger;
    }

    @Override
    public boolean accepts(Passengers passengers) {
        return passengers == Passengers.ROBOTS;
    }

    @Override
    public void serveDinner(Car car) {
        logger.trace("Serving dinner to robots in car " + car.getId());
        stats.addRobotDinner();
    }
}
