public class CarStation {
    private String name;
    private Queue<Car> queue;
    private Refuelable fuel;
    private Dineable dining;
    private Stats stats;
    private Logger logger;

    public CarStation(String name, Queue<Car> queue, Refuelable fuel, Dineable dining, Stats stats, Logger logger) {
        this.name = name;
        this.queue = queue;
        this.fuel = fuel;
        this.dining = dining;
        this.stats = stats;
        this.logger = logger;
    }

    public String getName() {
        return name;
    }

    public boolean canServe(Car car) {
        if (!fuel.accepts(car.getType())) {
            return false;
        }
        if (car.isDining()) {
            return dining.accepts(car.getPassengers());
        }
        return true;
    }

    public boolean isFull() {
        return queue.isFull();
    }

    public void addCar(Car car) {
        queue.enqueue(car);
        logger.trace("Car " + car.getId() + " added to the queue of " + name
                + " (" + queue.size() + " waiting)");
    }

    public void serveCars() {
        int served = 0;
        while (!queue.isEmpty()) {
            Car car = queue.dequeue();
            stats.addPassengers(car);
            if (car.isDining()) {
                dining.serveDinner(car);
            } else {
                stats.addNotDining();
            }
            fuel.refuel(car);
            stats.addServed();
            served++;
        }
        if (served > 0) {
            logger.info("Station " + name + " served " + served + " car(s)");
        }
    }
}
