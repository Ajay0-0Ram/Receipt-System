public class CreditPayment extends Payment {
    private String cardNumber;

    public CreditPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    public String getType() {
        return "Credit Card";
    }

    public String toString() {
        return super.toString() + ", Card Number: " + cardNumber;
    }
}
