public abstract class Payment {
    private double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract String getType();

    public void print() {
        System.out.println("Payment Type: " + getType() + ", Amount: $" + amount);
    }
}
