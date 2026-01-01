package airline;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class AirlineSystem {
    private final List<Flight> flights = new ArrayList<>();
    private final List<Passenger> passengers = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();


    public boolean addFlight(Flight flight) {
        if (flights.contains(flight)) return false; // uses Flight.equals()
        flights.add(flight);
        return true;
    }

    public List<Flight> getAllFlights() {
        return new ArrayList<>(flights);
    }

    public Optional<Flight> findFlightByNumber(String flightNumber) {
        if (flightNumber == null) return Optional.empty();
        String key = flightNumber.trim();
        return flights.stream()
                .filter(f -> f.getFlightNumber().equalsIgnoreCase(key))
                .findFirst();
    }

    public List<Flight> filterFlightsByRoute(String from, String to) {
        String f = (from == null) ? "" : from.trim();
        String t = (to == null) ? "" : to.trim();

        return flights.stream()
                .filter(x -> x.getFrom().equalsIgnoreCase(f) && x.getTo().equalsIgnoreCase(t))
                .collect(Collectors.toList());
    }

    public List<Flight> sortFlightsByPriceAsc() {
        return flights.stream()
                .sorted(Comparator.comparingDouble(Flight::getPrice))
                .collect(Collectors.toList());
    }

    public List<Flight> sortFlightsByDepartureStringAsc() {

        return flights.stream()
                .sorted(Comparator.comparing(Flight::getDepartureDateTime))
                .collect(Collectors.toList());
    }


    public boolean addPassenger(Passenger passenger) {
        if (passengers.contains(passenger)) return false; // uses Passenger.equals()
        passengers.add(passenger);
        return true;
    }

    public List<Passenger> getAllPassengers() {
        return new ArrayList<>(passengers);
    }

    public Optional<Passenger> findPassengerById(String passengerId) {
        if (passengerId == null) return Optional.empty();
        String key = passengerId.trim();
        return passengers.stream()
                .filter(p -> p.getId().equalsIgnoreCase(key))
                .findFirst();
    }


    public boolean createReservation(String reservationId, String flightNumber, String passengerId,
                                     int seatsBooked, String createdAt) {

        if (reservationId == null || reservationId.trim().isEmpty()) return false;
        if (reservations.stream().anyMatch(r -> r.getReservationId().equalsIgnoreCase(reservationId.trim())))
            return false;

        Optional<Flight> flightOpt = findFlightByNumber(flightNumber);
        Optional<Passenger> passengerOpt = findPassengerById(passengerId);

        if (flightOpt.isEmpty() || passengerOpt.isEmpty()) return false;

        Flight flight = flightOpt.get();
        Passenger passenger = passengerOpt.get();

        boolean booked = flight.bookSeats(seatsBooked);
        if (!booked) return false;

        Reservation res = new Reservation(reservationId.trim(), flight, passenger, seatsBooked, createdAt);
        reservations.add(res);
        return true;
    }

    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations);
    }

    public Optional<Reservation> findReservationById(String reservationId) {
        if (reservationId == null) return Optional.empty();
        String key = reservationId.trim();
        return reservations.stream()
                .filter(r -> r.getReservationId().equalsIgnoreCase(key))
                .findFirst();
    }

    public boolean cancelReservation(String reservationId) {
        Optional<Reservation> resOpt = findReservationById(reservationId);
        if (resOpt.isEmpty()) return false;

        Reservation res = resOpt.get();
        if (res.getStatus() == ReservationStatus.CANCELLED) return false;

        res.cancel();
        res.getFlight().releaseSeats(res.getSeatsBooked());
        return true;
    }

    public List<Reservation> filterReservationsByStatus(ReservationStatus status) {
        return reservations.stream()
                .filter(r -> r.getStatus() == status)
                .collect(Collectors.toList());
    }

    public List<Reservation> sortReservationsByCreatedAtAsc() {
        return reservations.stream()
                .sorted(Comparator.comparing(Reservation::getCreatedAt))
                .collect(Collectors.toList());
    }


    public void seedDemoData() {
        addFlight(new Flight("KC123", "Astana", "Almaty", "2026-01-10 14:30", 50, 25000));
        addFlight(new Flight("KC777", "Astana", "Dubai", "2026-01-15 09:10", 120, 180000));
        addFlight(new Flight("DV200", "Almaty", "Shymkent", "2026-01-08 18:00", 60, 15000));

        addPassenger(new Passenger("P001", "Aigerim Sadykova", "+7 777 111 22 33"));
        addPassenger(new Passenger("P002", "Dias Nurgali", "+7 701 222 33 44"));
    }
}

