 package airline;

import java.util.Objects;

public class Passenger extends Person {
    public Passenger(String passengerId, String fullName, String phone) {
        super(Objects.requireNonNull(passengerId, "passengerId").trim(), fullName, phone);
    }

    @Override
    public String getRole() {
        return "Passenger";
    }

    // equals/hashCode based on unique passenger id
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Passenger)) return false;
        Passenger other = (Passenger) o;
        return getId().equalsIgnoreCase(other.getId());
    }

    @Override
    public int hashCode() {
        return getId().toLowerCase().hashCode();
    }
}

