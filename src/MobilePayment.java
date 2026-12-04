import java.time.LocalDate;

public class MobilePayment extends Payment {
    private String transactionId;

    public MobilePayment(int paymentId, double amount, LocalDate date, String transactionId) {
        super(paymentId, amount, date);
        this.transactionId = Validator.notBlank("Transaction ID", transactionId);
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = Validator.notBlank("Transaction ID", transactionId);
    }

    @Override
    public boolean processPayment() {
        if (!transactionId.matches("[A-Za-z0-9]{6,}")) {
            System.out.println("Mobile payment failed: transaction ID must be at least 6 letters or digits.");
            return false;
        }
        System.out.println("Mobile payment of Tk " + getAmount() + " received. Transaction ID: " + transactionId);
        return true;
    }
}
