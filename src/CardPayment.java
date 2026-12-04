import java.time.LocalDate;

public class CardPayment extends Payment {
    private String cardNumber;

    public CardPayment(int paymentId, double amount, LocalDate date, String cardNumber) {
        super(paymentId, amount, date);
        this.cardNumber = Validator.notBlank("Card number", cardNumber);
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = Validator.notBlank("Card number", cardNumber);
    }

    @Override
    public boolean processPayment() {
        if (!cardNumber.matches("\\d{16}")) {
            System.out.println("Card payment failed: card number must be 16 digits.");
            return false;
        }
        System.out.println("Card (**** " + cardNumber.substring(12) + ") charged Tk " + getAmount() + ".");
        return true;
    }
}
