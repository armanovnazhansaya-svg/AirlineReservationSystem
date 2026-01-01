package airline;

import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        AirlineSystem system = new AirlineSystem();
        system.seedDemoData(); // можешь убрать, если не надо

        while (true) {
            printMenu();
            int choice = readInt("Choose: ");

            try {
                switch (choice) {
                    case 1 -> addFlightUI(system);
                    case 2 -> listFlightsUI(system);
                    case 3 -> addPassengerUI(system);
                    case 4 -> listPassengersUI(system);
                    case 5 -> createReservationUI(system);
                    case 6 -> listReservationsUI(system);
                    case 7 -> searchFlightUI(system);
                    case 8 -> filterFlightsRouteUI(system);
                    case 9 -> sortFlightsUI(system);
                    case 10 -> cancelReservationUI(system);
                    case 11 -> filterReservationsUI(system);
                    case 12 -> sortReservationsUI(system);
                    case 0 -> {
                        System.out.println("Bye!");
                        return;
                    }
                    default -> System.out.println("Invalid option.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("===== Airline Reservation System =====");
        System.out.println("1) Add Flight");
        System.out.println("2) List Flights");
        System.out.println("3) Add Passenger");
        System.out.println("4) List Passengers");
        System.out.println("5) Create Reservation");
        System.out.println("6) List Reservations");
        System.out.println("7) Search Flight by Number");
        System.out.println("8) Filter Flights by Route (from/to)");
        System.out.println("9) Sort Flights (price/date)");
        System.out.println("10) Cancel Reservation");
        System.out.println("11) Filter Reservations by Status");
        System.out.println("12) Sort Reservations by CreatedAt");
        System.out.println("0) Exit");
    }


    private static void addFlightUI(AirlineSystem system) {
        System.out.println("Add Flight:");
        String num = readLine("Flight number (e.g., KC123): ");
        String from = readLine("From: ");
        String to = readLine("To: ");
        String dt = readLine("Departure date-time (YYYY-MM-DD HH:MM): ");
        int seats = readInt("Total seats: ");
        double price = readDouble("Price: ");

        Flight flight = new Flight(num, from, to, dt, seats, price);
        boolean ok = system.addFlight(flight);
        System.out.println(ok ? "Flight added." : "Flight already exists.");
    }

    private static void listFlightsUI(AirlineSystem system) {
        System.out.println("Flights:");
        List<Flight> flights = system.getAllFlights();
        if (flights.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        flights.forEach(System.out::println);
    }

    private static void addPassengerUI(AirlineSystem system) {
        System.out.println("Add Passenger:");
        String id = readLine("Passenger ID (passport/IIN or custom like P003): ");
        String name = readLine("Full name: ");
        String phone = readLine("Phone: ");

        Passenger p = new Passenger(id, name, phone);
        boolean ok = system.addPassenger(p);
        System.out.println(ok ? "Passenger added." : "Passenger already exists.");
    }

    private static void listPassengersUI(AirlineSystem system) {
        System.out.println("Passengers:");
        List<Passenger> passengers = system.getAllPassengers();
        if (passengers.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        passengers.forEach(System.out::println);
    }

    private static void createReservationUI(AirlineSystem system) {
        System.out.println("Create Reservation:");
        String rid = readLine("Reservation ID (e.g., R001): ");
        String flightNum = readLine("Flight number: ");
        String passengerId = readLine("Passenger ID: ");
        int seats = readInt("Seats to book: ");
        String createdAt = readLine("Created at (YYYY-MM-DD HH:MM): ");

        boolean ok = system.createReservation(rid, flightNum, passengerId, seats, createdAt);
        System.out.println(ok ? "Reservation created." : "Failed (check IDs, seats, duplicates).");
    }

    private static void listReservationsUI(AirlineSystem system) {
        System.out.println("Reservations:");
        List<Reservation> res = system.getAllReservations();
        if (res.isEmpty()) {
            System.out.println("(empty)");
            return;
        }
        res.forEach(System.out::println);
    }

    private static void searchFlightUI(AirlineSystem system) {
        String num = readLine("Enter flight number: ");
        system.findFlightByNumber(num)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("Not found.")
                );
    }

    private static void filterFlightsRouteUI(AirlineSystem system) {
        String from = readLine("From: ");
        String to = readLine("To: ");
        List<Flight> filtered = system.filterFlightsByRoute(from, to);
        if (filtered.isEmpty()) {
            System.out.println("No flights for this route.");
            return;
        }
        filtered.forEach(System.out::println);
    }

    private static void sortFlightsUI(AirlineSystem system) {
        System.out.println("1) Sort by price (ASC)");
        System.out.println("2) Sort by departure date-time (ASC)");
        int c = readInt("Choose: ");

        List<Flight> sorted = (c == 1)
                ? system.sortFlightsByPriceAsc()
                : system.sortFlightsByDepartureStringAsc();

        sorted.forEach(System.out::println);
    }

    private static void cancelReservationUI(AirlineSystem system) {
        String rid = readLine("Reservation ID to cancel: ");
        boolean ok = system.cancelReservation(rid);
        System.out.println(ok ? "Reservation cancelled." : "Cancel failed.");
    }

    private static void filterReservationsUI(AirlineSystem system) {
        System.out.println("Status: 1) CREATED  2) CONFIRMED  3) CANCELLED");
        int c = readInt("Choose: ");
        ReservationStatus status = switch (c) {
            case 1 -> ReservationStatus.CREATED;
            case 2 -> ReservationStatus.CONFIRMED;
            case 3 -> ReservationStatus.CANCELLED;
            default -> ReservationStatus.CREATED;
        };

        List<Reservation> filtered = system.filterReservationsByStatus(status);
        if (filtered.isEmpty()) {
            System.out.println("No reservations with this status.");
            return;
        }
        filtered.forEach(System.out::println);
    }

    private static void sortReservationsUI(AirlineSystem system) {
        System.out.println("Reservations sorted by createdAt (ASC):");
        system.sortReservationsByCreatedAtAsc().forEach(System.out::println);
    }


    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
