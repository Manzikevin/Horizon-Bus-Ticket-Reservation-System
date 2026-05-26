package horizon;

public class Bus {
    private final String busNo;
    private final Route route;
    private final int totalSeats;
    private int availableSeats;

    public Bus(String busNo, Route route, int totalSeats) {
        this.busNo = busNo;
        this.route = route;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
    }

    public String getBusNo() { return busNo; }
    public Route getRoute() { return route; }
    public int getAvailableSeats() { return availableSeats; }

    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

    public void cancelSeat() {
        if (availableSeats < totalSeats) {
            availableSeats++;
        }
    }

    @Override
    public String toString() {
        return String.format("Bus No: %s | Route: %s -> %s | Available Seats: %d/%d",
                busNo, route.getSource(), route.getDestination(), availableSeats, totalSeats);
    }
}