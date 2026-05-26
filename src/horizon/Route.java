package horizon;

public class Route {
    private final String routeId;
    private final String source;
    private final String destination;
    private final double price;

    public Route(String routeId, String source, String destination, double price) {
        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.price = price;
    }

    public String getRouteId() { return routeId; }
    public String getSource() { return source; }
    public String getDestination() { return destination; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("[%s] %s to %s | Price: RWF %,.0f", routeId, source, destination, price);
    }
}