package ragav;

public class BusStop {
    private String name;
    private int x;
    private int y;
    private String arrivalTime;

    public BusStop(String name, int x, int y, String arrivalTime) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.arrivalTime = arrivalTime;
    }

    public String getName() { return name; }
    public int getX() { return x; }
    public int getY() { return y; }
    public String getArrivalTime() { return arrivalTime; }
}