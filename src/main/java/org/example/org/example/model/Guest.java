package org.example.model;

public class Guest {
    private final int guestId;
    private final String fullName;
    private final String phone;
    private final String email;

    public Guest(int guestId, String fullName, String phone, String email) {
        this.guestId = guestId;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    public int getGuestId() { return guestId; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "ID: " + guestId + " | Name: " + fullName + " | Phone: " + phone
                + " | Email: " + email;
    }
}
