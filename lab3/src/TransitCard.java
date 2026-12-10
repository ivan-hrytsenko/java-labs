import java.time.LocalDate;

public class TransitCard {
    private String id;
    private String type;
    private int ridesLeft;
    private double balance;
    private boolean isCumulative;
    private LocalDate expiryDate;

    public TransitCard(String id, String type, int ridesLeft, LocalDate expiryDate) {
        this.id = id;
        this.type = type;
        this.ridesLeft = ridesLeft;
        this.expiryDate = expiryDate;
        this.isCumulative = false;
        this.balance = 0.0;
    }

    public TransitCard(String id, String type, double balance) {
        this.id = id;
        this.type = type;
        this.balance = balance;
        this.isCumulative = true;
        this.expiryDate = null;
        this.ridesLeft = 0;
    }

    public String getId() { return id; }
    public String getType() { return type; }
    public int getRidesLeft() { return ridesLeft; }
    public double getBalance() { return balance; }
    public boolean isCumulative() { return isCumulative; }
    public LocalDate getExpiryDate() { return expiryDate; }

    public void deductRide() {
        if (ridesLeft > 0) ridesLeft--;
    }

    public void deductBalance(double amount) {
        if (balance >= amount) balance -= amount;
    }
}