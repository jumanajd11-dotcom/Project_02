public class Main {
    public static void main(String[] args) {

        System.out.println("Car Pooling System");
        System.out.println();

        Route route1 = new Route("Olaya", "King Saud University", 50.0);
        Route route2 = new Route("Airport", "Princess Nourah bint Abdulrahman University", 20.0);
        Route route3 = new Route("KAFD Metro Station", "Riyadh Park", 30.0);


        Car car1 = new Car("Car_101", route1, 10);
        Car car2 = new Car("Car_102", route2, 0);
        Car car3 = new Car("Car_103", route3, 5);

        Passenger[] arrayOfPassenger = new Passenger[3];
        arrayOfPassenger[0] = new Subscribers("Ahmed", "1001");
        arrayOfPassenger[1] = new Non_Subscribers("Ali", "1002", false);
        arrayOfPassenger[2] = new Non_Subscribers("Sara", "1003", true);

        try {
            arrayOfPassenger[0].reserveCar(car1);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            arrayOfPassenger[1].reserveCar(car2);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            arrayOfPassenger[2].reserveCar(car3);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        for (Passenger p : arrayOfPassenger) {
            p.display();
            System.out.println();
        }
    }
}
