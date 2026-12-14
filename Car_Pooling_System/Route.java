public class Route {

    private String start_Address;
    private String destination;
    private double trip_Price;

    public Route() {
    }

    public Route(String start_Address, String destination, double trip_Price) {
        this.start_Address = start_Address;
        this.destination = destination;
        this.trip_Price = trip_Price;
    }

    public void setStart_Address(String start_Address) {
        this.start_Address = start_Address;
    }

    public String getStart_Address() {
        return start_Address;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDestination() {
        return destination;
    }

    public void setTrip_Price(double trip_Price) {
        this.trip_Price = trip_Price;
    }

    public double getTrip_Price() {
        return trip_Price;
    }
}
