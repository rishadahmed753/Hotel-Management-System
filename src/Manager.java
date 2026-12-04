import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Manager extends Staff {
    private String department;
    private final List<Booking> approvedBookings = new ArrayList<>();   // Manager 0..1 --- approves ---> 0..* Booking

    public Manager(int userId, String name, String phone, int staffId, double salary, String department) {
        super(userId, name, phone, staffId, salary);
        this.department = Validator.notBlank("Department", department);
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = Validator.notBlank("Department", department);
    }

    public void approveBill() {
        System.out.println(getName() + " (" + department + ") approved the bill.");
    }

    // from the UML diagram
    public void approveBooking() {
        System.out.println(getName() + " is approving a booking.");
    }

    // real approval: booking must be fully paid, then it becomes CONFIRMED
    public void approveBooking(Booking booking) throws InvalidBookingException {
        if (booking == null) {
            throw new InvalidBookingException("No booking selected.");
        }
        booking.confirmBooking();
        booking.setApprovedBy(this);
        approvedBookings.add(booking);
        System.out.println(getName() + " approved booking #" + booking.getBookingId() + ".");
    }

    // from the UML diagram
    public void cancelBooking() {
        System.out.println(getName() + " is cancelling a booking.");
    }

    public void cancelBooking(Booking booking) throws InvalidBookingException {
        if (booking == null) {
            throw new InvalidBookingException("No booking selected.");
        }
        booking.cancelBooking();
        System.out.println(getName() + " cancelled booking #" + booking.getBookingId() + ".");
    }

    public List<Booking> getApprovedBookings() {
        return Collections.unmodifiableList(approvedBookings);
    }

    @Override
    public String getRole() {
        return "Manager";
    }
}
