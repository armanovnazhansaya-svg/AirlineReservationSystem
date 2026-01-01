package airline;

import java.util.Objects;

public class Reservation {
    private final String reservationId; // unique key
    private final Flight flight;
    private final Passenger passenger;
    private final int seatsBooked;
    private ReservationStatus status;
    private final String createdAt; // stored as String

    public Reservation(String reservationId, Flight flight, Passenger passenger,
                       int seatsBooked, String createdAt) {
        this.reservationId = Objects.requireNonNull(reservationId, "reservationId").trim();
        this.flight = Objects.requireNonNull(flight, "flight");
        this.passenger = Objects.requireNonNull(passenger, "passenger");
        if (seatsBooked <= 0) throw new IllegalArgumentException("seatsBooked must be > 0");
        this.seatsBooked = seatsBooked;
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt").trim();
        this.status = ReservationStatus.CREATED;
    }

    public String getReservationId() { return reservationId; }
    public Flight getFlight() { return flight; }
    public Passenger getPassenger() { return passenger; }
    public int getSeatsBooked() { return seatsBooked; }
    public ReservationStatus getStatus() { return status; }
    public String getCreatedAt() { return createdAt; }

    public void confirm() {
        if (status == ReservationStatus.CANCELLED) return;
        status = ReservationStatus.CONFIRMED;
    }

    public void cancel() {
        status = ReservationStatus.CANCELLED;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "reservationId='" + reservationId + '\'' +
                ", flight=" + flight.getFlightNumber() +
                ", passenger=" + passenger.getId() + " (" + passenger.getFullName() + ")" +
                ", seatsBooked=" + seatsBooked +
                ", status=" + status +
                ", createdAt='" + createdAt + '\'' +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Reservation)) return false;
        Reservation other = (Reservation) o;
        return reservationId.equalsIgnoreCase(other.reservationId);
    }

    @Override
    public int hashCode() {
        return reservationId.toLowerCase().hashCode();
    }
}
