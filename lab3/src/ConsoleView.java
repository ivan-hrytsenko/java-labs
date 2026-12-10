import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ConsoleView {
    private Registry registry;
    private Turnstile turnstile;
    private Map<String, TransitCard> issuedCards;
    private Scanner scanner;

    public ConsoleView(Registry registry, Turnstile turnstile) {
        this.registry = registry;
        this.turnstile = turnstile;
        this.issuedCards = new HashMap<>();
        this.scanner = new Scanner(System.in);
        initData();
    }

    private void initData() {
        TransitCard card1 = registry.issueCard("C-101", "Student", 10, LocalDate.now().plusDays(30));
        TransitCard card2 = registry.issueCard("C-102", "Regular", 5, LocalDate.now().plusDays(10));
        TransitCard card3 = registry.issueCumulativeCard("C-103", 50.0);
        TransitCard card4 = registry.issueCard("C-104", "Regular", 1, LocalDate.now().minusDays(1));

        issuedCards.put(card1.getId(), card1);
        issuedCards.put(card2.getId(), card2);
        issuedCards.put(card3.getId(), card3);
        issuedCards.put(card4.getId(), card4);
    }

    public void start() {
        while (true) {
            System.out.println("\n--- Tram Turnstile Menu ---");
            System.out.println("1. View issued cards");
            System.out.println("2. Pass through turnstile");
            System.out.println("3. Show statistics");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    showCards();
                    break;
                case "2":
                    processPass();
                    break;
                case "3":
                    turnstile.printStatistics();
                    break;
                case "0":
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    private void showCards() {
        System.out.println("--- Issued Cards ---");
        for (TransitCard card : issuedCards.values()) {
            if (card.isCumulative()) {
                System.out.println("ID: " + card.getId() + " | Type: " + card.getType() + " | Balance: " + card.getBalance());
            } else {
                System.out.println("ID: " + card.getId() + " | Type: " + card.getType() + " | Rides: " + card.getRidesLeft() + " | Expires: " + card.getExpiryDate());
            }
        }
    }

    private void processPass() {
        System.out.print("Enter card ID: ");
        String id = scanner.nextLine();
        TransitCard card = issuedCards.get(id);

        if (card == null) {
            System.out.println("Card not found!");
            return;
        }

        turnstile.pass(card);
    }
}