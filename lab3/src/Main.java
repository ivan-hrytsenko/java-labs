import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        System.out.println("Lab 3: Tram Turnstile System initialized.\n");
        
        Registry registry = new Registry();
        Turnstile turnstile = new Turnstile();

        TransitCard regular = registry.issueCard("C001", "Regular", 2, LocalDate.now().plusDays(5));
        TransitCard student = registry.issueCard("C002", "Student", 1, LocalDate.now().plusDays(5));
        TransitCard expired = registry.issueCard("C003", "Regular", 5, LocalDate.now().minusDays(1));
        TransitCard cumulative = registry.issueCumulativeCard("C004", 25.0);

        System.out.println("--- Testing Regular Card (2 rides) ---");
        turnstile.pass(regular);
        turnstile.pass(regular);
        turnstile.pass(regular);

        System.out.println("\n--- Testing Expired Card ---");
        turnstile.pass(expired);

        System.out.println("\n--- Testing Cumulative Card (25 UAH, fare 10) ---");
        turnstile.pass(cumulative);
        turnstile.pass(cumulative);
        turnstile.pass(cumulative);

        System.out.println();
        turnstile.printStatistics();
    }
}