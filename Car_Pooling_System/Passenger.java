public abstract class Passenger {

    private String name;
    private String id;
    private Car reserved_Car;
    private double trip_Cost;

    public Passenger() {
    }

    public Passenger(String name, String id) {
        this.name = name;
        this.id = id;
    }

    //Abstract method.
    public abstract void reserveCar(Car car) throws Exception;

    public void display() {
        System.out.println("Name : " + getName());
        System.out.println("Id : " + getId());
        if (reserved_Car != null) {
            System.out.println("Code car : " + reserved_Car.getCode());
            System.out.println("Route price : " + reserved_Car.getFixed_Route().getTrip_Price());
            System.out.println("Trip price : " + getTrip_Cost());
        } else {
            System.out.println("No car is reserved");
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }

    public void setReserved_Car(Car reserved_Car) {
        this.reserved_Car = reserved_Car;
    }

    public Car getReserved_Car() {
        return reserved_Car;
    }

    public void setTrip_Cost(double trip_Cost) {
        this.trip_Cost = trip_Cost;
    }

    public double getTrip_Cost() {
        return trip_Cost;
    }
}
