import java.time.LocalDate;

public class CashPayment extends Payment {

    public CashPayment(int paymentId, double amount, LocalDate date) {
        super(paymentId, amount, date);
    }

    @Override
    public boolean processPayment() {
        System.out.println("Cash payment of Tk " + getAmount() + " received.");
        return true;
    }
}
