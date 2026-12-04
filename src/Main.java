import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        // creating objects of different subclasses
        RegularGuest regular = new RegularGuest(1, "Rahim", "01711111111", 101, "NID-1001", 3);
        VIPGuest vip = new VIPGuest(2, "Karim", "01722222222", 102, "NID-1002", 2);
        CorporateGuest corporate = new CorporateGuest(3, "Sadia", "01733333333", 103, "NID-1003", "TechNova Ltd");
        Receptionist receptionist = new Receptionist(4, "Nusrat", "01744444444", 201, 25000, "Morning");
        Housekeeper housekeeper = new Housekeeper(5, "Jamal", "01755555555", 202, 18000, 3);
        Chef chef = new Chef(6, "Babul", "01766666666", 203, 35000, "Bengali Cuisine");
        Waiter waiter = new Waiter(7, "Hasan", "01777777777", 204, 20000, 5);
        Security security = new Security(8, "Alamgir", "01788888888", 205, 17000, 1);
        Driver driver = new Driver(9, "Rafiq", "01799999999", 206, 19000, "DHAKA-1234");
        Manager manager = new Manager(10, "Farida", "01811111111", 207, 60000, "Front Office");
        SystemAdmin sysAdmin = new SystemAdmin(11, "Imran", "01822222222", 301, 2);

        // one User array holds all different types
        User[] users = { regular, vip, corporate, receptionist, housekeeper, chef,
                waiter, security, driver, manager, sysAdmin };

        System.out.println("===== 1. Runtime Polymorphism Demo (User) =====");
        for (User user : users) {
            System.out.println("----------------------------");
            System.out.println("getRole() -> " + user.getRole());
            user.showInfo();
            System.out.println("Login status: " + user.login());
        }
        System.out.println("----------------------------");

        System.out.println("\n===== 2. Specific Operations =====");
        regular.bookRoom();
        regular.cancelBooking();
        vip.bookRoom();
        System.out.println("VIP discount: " + vip.getDiscount() + "%");
        System.out.println("Corporate bulk rate: " + corporate.getBulkRate() + "%");
        receptionist.checkIn();
        housekeeper.cleanRoom();
        chef.cookFood();
        waiter.takeOrder();
        security.checkVisitor();
        driver.pickGuest();
        manager.approveBill();
        manager.approveBooking();
        manager.cancelBooking();
        sysAdmin.resetPassword();

        System.out.println("\n===== 3. Booking Flow (Room, Booking, Payment) =====");
        Room room101 = new Room(101, "Deluxe", 5000);
        Room room102 = new Room(102, "Standard", 3000);
        LocalDate today = LocalDate.now();

        try {
            Booking b1 = regular.bookRoom(room101, today.plusDays(1), today.plusDays(3));   // 2 nights = Tk 10000
            System.out.println(b1);

            b1.addPayment(new CardPayment(1, 6000, today, "1234567812345678"));
            b1.addPayment(new MobilePayment(2, 4000, today, "TXN90817"));
            System.out.println(b1);

            manager.approveBooking(b1);
            b1.getPayments().get(0).showReceipt();
            System.out.println(b1);
        } catch (HotelException e) {
            System.out.println("Booking error: " + e.getMessage());
        }

        // polymorphism with Payment: same call, different behaviour
        System.out.println("\n===== 4. Runtime Polymorphism Demo (Payment) =====");
        Payment[] payments = {
                new CashPayment(10, 500, today),
                new CardPayment(11, 500, today, "8765432187654321"),
                new MobilePayment(12, 500, today, "BKASH123")
        };
        for (Payment p : payments) {
            System.out.println(p.getClass().getSimpleName() + " -> " + p.processPayment());
        }

        System.out.println("\n===== 5. Exception Handling Tests =====");

        // 1) room already booked
        try {
            vip.bookRoom(room101, today.plusDays(1), today.plusDays(2));
        } catch (RoomNotAvailableException e) {
            System.out.println("[Test 1] " + e.getMessage());
        }

        // 2) wrong dates (unchecked InvalidInputException)
        try {
            vip.bookRoom(room102, today.plusDays(5), today.plusDays(2));
        } catch (RoomNotAvailableException | InvalidInputException e) {
            System.out.println("[Test 2] " + e.getMessage());
        }

        // 3) invalid card number -> payment fails
        try {
            Booking b2 = vip.bookRoom(room102, today.plusDays(2), today.plusDays(3));
            b2.addPayment(new CardPayment(20, 3000, today, "1234"));
        } catch (PaymentFailedException e) {
            System.out.println("[Test 3] " + e.getMessage());
        } catch (HotelException e) {
            System.out.println("[Test 3] Other error: " + e.getMessage());
        }

        // 4) approve a booking that is not fully paid
        try {
            Booking b2 = vip.getBookings().get(0);
            manager.approveBooking(b2);
        } catch (InvalidBookingException e) {
            System.out.println("[Test 4] " + e.getMessage());
        }

        // 5) paying more than the amount due
        try {
            Booking b2 = vip.getBookings().get(0);
            b2.addPayment(new CashPayment(21, 9999, today));
        } catch (HotelException e) {
            System.out.println("[Test 5] " + e.getMessage());
        }

        // 6) cancel a booking twice, and cancel somebody else's booking
        try {
            Booking b2 = vip.getBookings().get(0);
            vip.cancelBooking(b2);
            System.out.println("[Test 6] Booking #" + b2.getBookingId() + " cancelled, status: " + b2.getStatus()
                    + ", " + room102);
            vip.cancelBooking(b2);
        } catch (InvalidBookingException e) {
            System.out.println("[Test 6] " + e.getMessage());
        }
        try {
            corporate.cancelBooking(regular.getBookings().get(0));
        } catch (InvalidBookingException e) {
            System.out.println("[Test 7] " + e.getMessage());
        }

        // 7) bad data in constructors and setters
        try {
            new Waiter(30, "Sabbir", "12345", 401, 15000, 2);
        } catch (InvalidInputException e) {
            System.out.println("[Test 8] " + e.getMessage());
        }
        try {
            new Chef(31, "  ", "01712345678", 402, 15000, "Thai");
        } catch (InvalidInputException e) {
            System.out.println("[Test 9] " + e.getMessage());
        }
        try {
            manager.setSalary(-500);
        } catch (InvalidInputException e) {
            System.out.println("[Test 10] " + e.getMessage());
        }
        try {
            vip.setVipLevel(9);
        } catch (InvalidInputException e) {
            System.out.println("[Test 11] " + e.getMessage());
        }

        // finally block always runs
        try {
            regular.viewBookings();
        } finally {
            System.out.println("\nDemo finished.");
        }
    }
}
