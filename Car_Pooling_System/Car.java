public class Car {

    private String code;
    private Route fixed_Route;
    private int maximum_Capacity;

    public Car() {
    }

    public Car(String code, Route fixed_Route, int maximum_Capacity) {
        this.code = code;
        this.fixed_Route = fixed_Route;
        this.maximum_Capacity = maximum_Capacity;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public void setFixed_Route(Route fixed_Route) {
        this.fixed_Route = fixed_Route;
    }

    public Route getFixed_Route() {
        return fixed_Route;
    }

    public void setMaximum_Capacity(int maximum_Capacity) {
        this.maximum_Capacity = maximum_Capacity;
    }

    public int getMaximum_Capacity() {
        return maximum_Capacity;
    }
}
