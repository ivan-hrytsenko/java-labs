public class Registry {
    public TransitCard issueCard(String id, String type, int rides, java.time.LocalDate date) {
        return new TransitCard(id, type, rides, date);
    }

    public TransitCard issueCumulativeCard(String id, double balance) {
        return new TransitCard(id, "Regular", balance);
    }
}