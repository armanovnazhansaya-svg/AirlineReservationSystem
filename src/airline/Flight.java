package airline;

import java.util.Objects;

public class Flight {
    private final String flightNumber; // unique key
    private String from;
    private String to;
    private String departureDateTime; // stored as String
    private int seatsTotal;
    private int seatsAvailable;
    private double price;

    public Flight(String flightNumber, String from, String to, String departureDateTime,
                  int seatsTotal, double price) {

        this.flightNumber = Objects.requireNonNull(flightNumber, "flightNumber").trim();
        setFrom(from);
        setTo(to);
        setDepartureDateTime(departureDateTime);
        setSeatsTotal(seatsTotal);
        setPrice(price);

        this.seatsAvailable = seatsTotal;
    }

    public String getFlightNumber() { return flightNumber; }
    public String getFrom() { return from; }
    public String getTo() { return to; }
    public String getDepartureDateTime() { return departureDateTime; }
    public int getSeatsTotal() { return seatsTotal; }
    public int getSeatsAvailable() { return seatsAvailable; }
    public double getPrice() { return price; }

    public void setFrom(String from) {
        if (from == null || from.trim().isEmpty()) throw new IllegalArgumentException("From is required");
        this.from = from.trim();
    }

    public void setTo(String to) {
        if (to == null || to.trim().isEmpty()) throw new IllegalArgumentException("To is required");
        this.to = to.trim();
    }

    public void setDepartureDateTime(String departureDateTime) {
        if (departureDateTime == null || departureDateTime.trim().isEmpty())
            throw new IllegalArgumentException("Departure date/time is required");
        this.departureDateTime = departureDateTime.trim();
    }

    public void setSeatsTotal(int seatsTotal) {
        if (seatsTotal <= 0) throw new IllegalArgumentException("Seats must be > 0");
        this.seatsTotal = seatsTotal;
        if (seatsAvailable > seatsTotal) seatsAvailable = seatsTotal;
    }

    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price must be >= 0");
        this.price = price;
    }

    public boolean bookSeats(int count) {
        if (count <= 0) return false;
        if (seatsAvailable >= count) {
            seatsAvailable -= count;
            return true;
        }
        return false;
    }

    public void releaseSeats(int count) {
        if (count <= 0) return;
        seatsAvailable = Math.min(seatsTotal, seatsAvailable + count);
    }

    @Override
    public String toString() {
        return "Flight{" +
                "flightNumber='" + flightNumber + '\'' +
                ", from='" + from + '\'' +
                ", to='" + to + '\'' +
                ", departureDateTime='" + departureDateTime + '\'' +
                ", seatsAvailable=" + seatsAvailable + "/" + seatsTotal +
                ", price=" + price +
                '}';
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Flight)) return false;
        Flight other = (Flight) o;
        return flightNumber.equalsIgnoreCase(other.flightNumber);
    }

    @Override
    public int hashCode() {
        return flightNumber.toLowerCase().hashCode();
    }
}
