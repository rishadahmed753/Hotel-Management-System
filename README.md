# Hotel Management System

OOP course project (Java).

## UML Class Diagram

![Hotel UML](docs/Hotel-UML.png)

PDF version: [docs/Hotel-UML.pdf](docs/Hotel-UML.pdf)

## OOP Concepts Used
- **Abstraction:** `User` and `Payment` are abstract (`getRole()`, `processPayment()`)
- **Inheritance:** `User` → `Guest` → `RegularGuest` / `VIPGuest` / `CorporateGuest`; `User` → `Staff` → `Receptionist` / `Housekeeper` / `Chef` / `Waiter` / `Security` / `Driver` / `Manager`; `User` → `Admin` → `SystemAdmin`; `Payment` → `CashPayment` / `CardPayment` / `MobilePayment`
- **Polymorphism (overriding):** a `User[]` and a `Payment[]` array hold different objects, and each object's own `getRole()`, `showInfo()` or `processPayment()` runs
- **Overloading:** `Guest.bookRoom()` / `bookRoom(Room, LocalDate, LocalDate)`, `Manager.approveBooking()` / `approveBooking(Booking)`
- **Encapsulation:** private fields with validated getters and setters
- **Association:** Guest makes Booking, Booking reserves Room, Booking is paid by Payment, Manager approves Booking

## Exception Handling
| Exception | Type | When it is thrown |
|---|---|---|
| `InvalidInputException` | unchecked | bad data in a constructor or setter (empty name, wrong phone, negative salary, wrong dates) |
| `RoomNotAvailableException` | checked | the room is already booked |
| `InvalidBookingException` | checked | cancel twice, approve an unpaid booking, cancel someone else's booking, overpayment |
| `PaymentFailedException` | checked | `processPayment()` returns false (for example a card number that is not 16 digits) |

All checked exceptions extend `HotelException`. `Main.java` shows try/catch, multi-catch and `finally`.

## How to Run
```bash
cd src
javac *.java
java Main
```

## Team Members
- Easin Farhad Rishad
- F.M.Yasin
- Atther Islam
- Tamim Al jaber
- Afran Ahamed Sabbir
