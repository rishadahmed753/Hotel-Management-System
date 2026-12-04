import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Booking {
    public static final String PENDING = "PENDING";
    public static final String CONFIRMED = "CONFIRMED";
    public static final String CANCELLED = "CANCELLED";

    private static int nextId = 5001;

    private int bookingId;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private String status;

    private final Guest guest;                                    // made by 1 Guest
    private final Room room;                                      // Booking 0..* --- reserves ---> 1 Room
    private final List<Payment> payments = new ArrayList<>();     // Booking 1 --- paid by ---> 0..* Payment
    private Manager approvedBy;                                   // approved by 0..1 Manager

    public Booking(Guest guest, Room room, LocalDate checkInDate, LocalDate checkOutDate)
            throws RoomNotAvailableException {
        if (guest == null) {
            throw new InvalidInputException("Guest is required.");
        }
        if (room == null) {
            throw new InvalidInputException("Room is required.");
        }
        checkDates(checkInDate, checkOutDate);
        if (!room.isAvailable()) {
            throw new RoomNotAvailableException("Room " + room.getRoomNo() + " is not available.");
        }

        this.guest = guest;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.status = PENDING;
        this.bookingId = nextId++;
        room.setAvailable(false);     // room is reserved for this booking
    }

    private static void checkDates(LocalDate in, LocalDate out) {
        if (in == null || out == null) {
            throw new InvalidInputException("Check-in and check-out dates are required.");
        }
        if (in.isBefore(LocalDate.now())) {
            throw new InvalidInputException("Check-in date cannot be in the past.");
        }
        if (!out.isAfter(in)) {
            throw new InvalidInputException("Check-out date must be after the check-in date.");
        }
    }

    public int getBookingId() {
        return bookingId;
    }

    public void setBookingId(int bookingId) {
        this.bookingId = Validator.positive("Booking ID", bookingId);
    }

    public LocalDate getCheckInDate() {
        return checkInDate;
    }

    public void setCheckInDate(LocalDate checkInDate) {
        checkDates(checkInDate, checkOutDate);
        this.checkInDate = checkInDate;
    }

    public LocalDate getCheckOutDate() {
        return checkOutDate;
    }

    public void setCheckOutDate(LocalDate checkOutDate) {
        checkDates(checkInDate, checkOutDate);
        this.checkOutDate = checkOutDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (!PENDING.equals(status) && !CONFIRMED.equals(status) && !CANCELLED.equals(status)) {
            throw new InvalidInputException("Status must be PENDING, CONFIRMED or CANCELLED.");
        }
        this.status = status;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public Manager getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(Manager manager) {
        this.approvedBy = manager;
    }

    public List<Payment> getPayments() {
        return Collections.unmodifiableList(payments);
    }

    public long getNights() {
        return ChronoUnit.DAYS.between(checkInDate, checkOutDate);
    }

    public double getTotalAmount() {
        return getNights() * room.getPrice();
    }

    public double getPaidAmount() {
        double sum = 0;
        for (Payment p : payments) {
            sum += p.getAmount();
        }
        return sum;
    }

    // processes the payment and links it to this booking
    public void addPayment(Payment payment) throws InvalidBookingException, PaymentFailedException {
        if (payment == null) {
            throw new InvalidBookingException("No payment given.");
        }
        if (CANCELLED.equals(status)) {
            throw new InvalidBookingException("Cannot pay for a cancelled booking.");
        }
        double due = getTotalAmount() - getPaidAmount();
        if (payment.getAmount() > due) {
            throw new InvalidBookingException("Payment of Tk " + payment.getAmount()
                    + " is more than the amount due (Tk " + due + ").");
        }
        if (!payment.processPayment()) {
            throw new PaymentFailedException("Payment #" + payment.getPaymentId() + " failed.");
        }
        payments.add(payment);
    }

    public void confirmBooking() throws InvalidBookingException {
        if (!PENDING.equals(status)) {
            throw new InvalidBookingException("Only a pending booking can be confirmed. Current status: " + status);
        }
        double due = getTotalAmount() - getPaidAmount();
        if (due > 0) {
            throw new InvalidBookingException("Full payment is needed before confirming. Amount due: Tk " + due);
        }
        status = CONFIRMED;
    }

    public void cancelBooking() throws InvalidBookingException {
        if (CANCELLED.equals(status)) {
            throw new InvalidBookingException("Booking #" + bookingId + " is already cancelled.");
        }
        status = CANCELLED;
        room.setAvailable(true);      // room is free again
    }

    @Override
    public String toString() {
        return "Booking #" + bookingId + " | Guest: " + guest.getName()
                + " | Room " + room.getRoomNo()
                + " | " + checkInDate + " to " + checkOutDate + " (" + getNights() + " nights)"
                + " | Total: Tk " + getTotalAmount()
                + " | Paid: Tk " + getPaidAmount()
                + " | Status: " + status;
    }
}
