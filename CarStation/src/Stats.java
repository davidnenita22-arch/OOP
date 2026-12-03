public class Stats {
    private int total;
    private int rejected;
    private int served;
    private int unserved;
    private int electric;
    private int gas;
    private int people;
    private int robots;
    private int dining;
    private int notDining;
    private int diningPeople;
    private int diningRobots;
    private int consumptionElectric;
    private int consumptionGas;

    public void addTotal() { total++; }
    public void addRejected() { rejected++; }
    public void addServed() { served++; }
    public void addUnserved() { unserved++; }
    public void addNotDining() { notDining++; }

    public void addElectric(int consumption) {
        electric++;
        consumptionElectric += consumption;
    }

    public void addGas(int consumption) {
        gas++;
        consumptionGas += consumption;
    }

    public void addPeopleDinner() {
        dining++;
        diningPeople++;
    }

    public void addRobotDinner() {
        dining++;
        diningRobots++;
    }

    public void addPassengers(Car car) {
        if (car.getPassengers() == Passengers.PEOPLE) {
            people++;
        } else {
            robots++;
        }
    }

    public String toJson() {
        return "{\"TOTAL\": " + total + ", \"REJECTED\": " + rejected
                + ", \"ELECTRIC\": " + electric + ", \"GAS\": " + gas
                + ", \"PEOPLE\": " + people + ", \"ROBOTS\": " + robots
                + ", \"DINING\": " + dining + ", \"NOT_DINING\": " + notDining
                + ", \"DINING_BY\": {\"PEOPLE\": " + diningPeople + ", \"ROBOTS\": " + diningRobots + "}"
                + ", \"CONSUMPTION\": {\"ELECTRIC\": " + consumptionElectric + ", \"GAS\": " + consumptionGas + "}}";
    }

    public String getSummary() {
        return "served: " + served + ", rejected: " + rejected + ", unserved: " + unserved;
    }
}
