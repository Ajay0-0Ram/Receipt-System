public class DebitPayment extends Payment {
    private String cardNumber;

    public DebitPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    public String getType() {
        return "Debit Card";
    }

    public String toString() {
        return super.toString() + ", Card Number: " + cardNumber;
    }
}
