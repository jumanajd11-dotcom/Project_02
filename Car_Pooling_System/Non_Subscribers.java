public class Non_Subscribers extends Passenger {

    private final double discount = 0.1;

    private boolean discount_Coupon;

    public Non_Subscribers() {

    }

    public Non_Subscribers(String name, String id, boolean discount_Coupon) {
        super(name, id);
        this.discount_Coupon = discount_Coupon;
    }

    @Override
    public void reserveCar(Car car) throws Exception {
        if (car.getMaximum_Capacity() == 0) {
            throw new Exception("Car " + car.getCode() + " is full, maximum capacity is 0");
        }
        setReserved_Car(car);
        if (discount_Coupon) {
            setTrip_Cost(car.getFixed_Route().getTrip_Price() - (car.getFixed_Route().getTrip_Price() * discount));
        } else {
            setTrip_Cost(car.getFixed_Route().getTrip_Price());
        }
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Has discount coupon: " + discount_Coupon);
    }

    public void setDiscount_Coupon(boolean discount_Coupon) {
        this.discount_Coupon = discount_Coupon;
    }

    public boolean isDiscount_Coupon() {
        return discount_Coupon;
    }
}
