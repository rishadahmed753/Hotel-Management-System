import java.util.List;

public class RegularGuest extends Guest {
    private int visitCount;

    public RegularGuest(int userId, String name, String phone, int guestId, String idNumber, int visitCount) {
        super(userId, name, phone, guestId, idNumber);
        this.visitCount = Validator.nonNegative("Visit count", visitCount);
    }

    public int getVisitCount() {
        return visitCount;
    }

    public void setVisitCount(int visitCount) {
        this.visitCount = Validator.nonNegative("Visit count", visitCount);
    }

    public void viewBookings() {
        List<Booking> list = getBookings();
        System.out.println(getName() + " is viewing bookings. Total visits: " + visitCount);
        if (list.isEmpty()) {
            System.out.println("  No bookings yet.");
        }
        for (Booking b : list) {
            System.out.println("  " + b);
        }
    }

    @Override
    public String getRole() {
        return "Regular Guest";
    }
}
