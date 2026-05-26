package horizon;

public class Booking {
    private static int idCounter = 1000;
    private final String ticketId;
    private final Customer customer;
    private final Bus bus;

    public Booking(Customer customer, Bus bus) {
        this.ticketId = "HZ" + (++idCounter);
        this.customer = customer;
        this.bus = bus;
    }

    public String getTicketId() { return ticketId; }
    public Bus getBus() { return bus; }

    public void displayTicket() {
        System.out.println("\n------- HORIZON TICKET -------");
        System.out.println("Ticket ID:   " + ticketId);
        System.out.println("Passenger:   " + customer.getName());
        System.out.println("Phone:       " + customer.getPhone());
        System.out.println("Bus Number:  " + bus.getBusNo());
        System.out.println("From:        " + bus.getRoute().getSource());
        System.out.println("To:          " + bus.getRoute().getDestination());
        System.out.println("Fare paid:   RWF " + bus.getRoute().getPrice());
        System.out.println("------------------------------");
    }
}