import java.time.LocalDate;

public abstract class Payment {
    private int paymentId;
    private double amount;
    private LocalDate date;

    public Payment(int paymentId, double amount, LocalDate date) {
        this.paymentId = Validator.positive("Payment ID", paymentId);
        this.amount = Validator.positive("Amount", amount);
        if (date == null) {
            throw new InvalidInputException("Payment date is required.");
        }
        this.date = date;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = Validator.positive("Payment ID", paymentId);
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = Validator.positive("Amount", amount);
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        if (date == null) {
            throw new InvalidInputException("Payment date is required.");
        }
        this.date = date;
    }

    // each payment type checks and processes in its own way
    public abstract boolean processPayment();

    public void showReceipt() {
        System.out.println("--- Receipt ---");
        System.out.println("Payment ID: " + paymentId);
        System.out.println("Type: " + getClass().getSimpleName());
        System.out.println("Amount: Tk " + amount);
        System.out.println("Date: " + date);
    }
}
