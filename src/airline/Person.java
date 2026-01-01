package airline;

import java.util.Objects;

public abstract class Person {
    private final String id;
    private String fullName;
    private String phone;

    public Person(String id, String fullName, String phone) {
        this.id = Objects.requireNonNull(id, "id cannot be null").trim();
        setFullName(fullName);
        setPhone(phone);
    }

    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }

    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().length() < 3) {
            throw new IllegalArgumentException("Full name must be at least 3 characters.");
        }
        this.fullName = fullName.trim();
    }

    public void setPhone(String phone) {
        if (phone == null || phone.trim().length() < 5) {
            throw new IllegalArgumentException("Phone is invalid.");
        }
        this.phone = phone.trim();
    }


    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + "{id='" + id + "', fullName='" + fullName + "', phone='" + phone + "'}";
    }
}
