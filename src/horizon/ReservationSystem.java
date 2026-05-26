package horizon;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ReservationSystem {
    private final List<Route> routes = new ArrayList<>();
    private final List<Bus> buses = new ArrayList<>();
    private final List<Booking> activeBookings = new ArrayList<>();
    private final Scanner scanner = new Scanner(System.in);

    public ReservationSystem() {
        initializeData();
    }

    private void initializeData() {
        Route r1 = new Route("R01", "Kigali", "Huye", 3500);
        Route r2 = new Route("R02", "Kigali", "Rubavu", 4500);
        Route r3 = new Route("R03", "Kigali", "Musanze", 3000);

        routes.add(r1);
        routes.add(r2);
        routes.add(r3);

        buses.add(new Bus("RAD 101 A", r1, 30));
        buses.add(new Bus("RAC 202 B", r2, 30));
        buses.add(new Bus("RAE 303 C", r3, 2));
    }

    public void start() {
        int choice;
        do {
            System.out.println("\n=== HORIZON BUS RESERVATION SYSTEM ===");
            System.out.println("1. View Available Routes & Buses");
            System.out.println("2. Book a Ticket");
            System.out.println("3. Cancel a Ticket");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> displayBuses();
                case 2 -> bookTicket();
                case 3 -> cancelTicket();
                case 4 -> System.out.println("Thank you for using Horizon. Safe journey!");
                default -> System.out.println("Invalid option. Please try again.");
            }
        } while (choice != 4);
    }

    private void displayBuses() {
        System.out.println("\n--- Available Buses and Routes ---");
        for (Bus bus : buses) {
            System.out.println(bus);
        }
    }

    private void bookTicket() {
        System.out.println("\n--- Ticket Booking ---");
        displayBuses();

        System.out.print("\nEnter Bus Number to book: ");
        String busNo = scanner.nextLine().trim();

        Bus selectedBus = null;
        for (Bus bus : buses) {
            if (bus.getBusNo().equalsIgnoreCase(busNo)) {
                selectedBus = bus;
                break;
            }
        }

        if (selectedBus == null) {
            System.out.println("Bus not found!");
            return;
        }

        if (selectedBus.getAvailableSeats() <= 0) {
            System.out.println("Sorry, this bus is already fully booked!");
            return;
        }

        System.out.print("Enter Passenger Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = scanner.nextLine();

        Customer customer = new Customer(name, phone);

        if (selectedBus.bookSeat()) {
            Booking booking = new Booking(customer, selectedBus);
            activeBookings.add(booking);
            System.out.println("\n Booking successful!");
            booking.displayTicket();
        } else {
            System.out.println("Booking failed.");
        }
    }

    private void cancelTicket() {
        System.out.println("\n--- Ticket Cancellation ---");
        System.out.print("Enter your Ticket ID (e.g., HZ1001): ");
        String ticketId = scanner.nextLine().trim();

        Booking bookingToRemove = null;
        for (Booking booking : activeBookings) {
            if (booking.getTicketId().equalsIgnoreCase(ticketId)) {
                bookingToRemove = booking;
                break;
            }
        }

        if (bookingToRemove != null) {
            bookingToRemove.getBus().cancelSeat();
            activeBookings.remove(bookingToRemove);
            System.out.println("Ticket " + ticketId + " has been successfully cancelled.");
        } else {
            System.out.println("Invalid Ticket ID. No active booking found.");
        }
    }

    public static void main(String[] args) {
        new ReservationSystem().start();
    }
}