public class Turnstile {
    private int allowedCount = 0;
    private int deniedCount = 0;

    public boolean pass(TransitCard card) {
        return false;
    }

    public void printStatistics() {
        System.out.println("Allowed: " + allowedCount);
        System.out.println("Denied: " + deniedCount);
    }
}