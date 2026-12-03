public class Car {
    private int id;
    private CarType type;
    private Passengers passengers;
    private boolean dining;
    private int consumption;

    public Car(int id, CarType type, Passengers passengers, boolean dining, int consumption) {
        this.id = id;
        this.type = type;
        this.passengers = passengers;
        this.dining = dining;
        this.consumption = consumption;
    }

    public int getId() {
        return id;
    }

    public CarType getType() {
        return type;
    }

    public Passengers getPassengers() {
        return passengers;
    }

    public boolean isDining() {
        return dining;
    }

    public int getConsumption() {
        return consumption;
    }

    @Override
    public String toString() {
        return "car " + id + " (" + type + " " + passengers + ", dining: " + dining
                + ", consumption: " + consumption + ")";
    }
}
