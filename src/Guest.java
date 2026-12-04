import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Guest extends User {
    private int guestId;
    private String idNumber;
    private final List<Booking> bookings = new ArrayList<>();   // Guest 1 --- makes ---> 0..* Booking

    public Guest(int userId, String name, String phone, int guestId, String idNumber) {
        super(userId, name, phone);
        this.guestId = Validator.positive("Guest ID", guestId);
        this.idNumber = Validator.notBlank("ID number", idNumber);
    }

    public int getGuestId() {
        return guestId;
    }

    public void setGuestId(int guestId) {
        this.guestId = Validator.positive("Guest ID", guestId);
    }

    public String getIdNumber() {
        return idNumber;
    }

    public void setIdNumber(String idNumber) {
        this.idNumber = Validator.notBlank("ID number", idNumber);
    }

    // from the UML diagram
    public void bookRoom() {
        System.out.println(getName() + " is booking a room.");
    }

    // real booking: creates a Booking object linked to this guest and the room
    public Booking bookRoom(Room room, LocalDate checkIn, LocalDate checkOut) throws RoomNotAvailableException {
        Booking booking = new Booking(this, room, checkIn, checkOut);
        bookings.add(booking);
        return booking;
    }

    // from the UML diagram
    public void cancelBooking() {
        System.out.println(getName() + " is cancelling a booking.");
    }

    // real cancel: a guest can only cancel his or her own booking
    public void cancelBooking(Booking booking) throws InvalidBookingException {
        if (booking == null) {
            throw new InvalidBookingException("No booking selected.");
        }
        if (!bookings.contains(booking)) {
            throw new InvalidBookingException("Booking #" + booking.getBookingId()
                    + " does not belong to " + getName() + ".");
        }
        booking.cancelBooking();
    }

    public List<Booking> getBookings() {
        return Collections.unmodifiableList(bookings);
    }

    @Override
    public String getRole() {
        return "Guest";
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println("Guest ID: " + guestId);
        System.out.println("ID Number: " + idNumber);
    }
}
