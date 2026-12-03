public class NoDining implements Dineable {

    @Override
    public boolean accepts(Passengers passengers) {
        return false;
    }

    @Override
    public void serveDinner(Car car) {
    }
}
