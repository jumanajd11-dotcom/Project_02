public class Subscribers extends Passenger {

    private final double discount = 0.5;

    public Subscribers() {
    }

    public Subscribers(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaximum_Capacity() == 0) {
            throw new Exception("Car " + car.getCode() + " is full, maximum capacity is 0");
        }
        setReserved_Car(car);
        setTrip_Cost(car.getFixed_Route().getTrip_Price() - (car.getFixed_Route().getTrip_Price() * discount));
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Discount is: 50%");
    }
}
