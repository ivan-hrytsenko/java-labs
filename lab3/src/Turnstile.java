import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class Turnstile {
    private int totalAllowed = 0;
    private int totalDenied = 0;
    private Map<String, Integer> allowedByType = new HashMap<>();
    private Map<String, Integer> deniedByType = new HashMap<>();
    private final double FARE = 10.0;

    public boolean pass(TransitCard card) {
        boolean isValid = false;

        if (card == null) {
            return false;
        }

        if (card.isCumulative()) {
            if (card.getBalance() >= FARE) {
                card.deductBalance(FARE);
                isValid = true;
            }
        } else {
            if (card.getExpiryDate() != null && !card.getExpiryDate().isBefore(LocalDate.now()) && card.getRidesLeft() > 0) {
                card.deductRide();
                isValid = true;
            }
        }

        if (isValid) {
            totalAllowed++;
            allowedByType.put(card.getType(), allowedByType.getOrDefault(card.getType(), 0) + 1);
            System.out.println("Access granted for card " + card.getId() + " (" + card.getType() + ")");
            return true;
        } else {
            totalDenied++;
            deniedByType.put(card.getType(), deniedByType.getOrDefault(card.getType(), 0) + 1);
            System.out.println("Access denied for card " + card.getId());
            return false;
        }
    }

    public void printStatistics() {
        System.out.println("--- Turnstile Statistics ---");
        System.out.println("Total Allowed: " + totalAllowed);
        System.out.println("Total Denied: " + totalDenied);
        System.out.println("Allowed by type: " + allowedByType);
        System.out.println("Denied by type: " + deniedByType);
    }
}