public class Main {
    public static void main(String[] args) {
        Registry registry = new Registry();
        Turnstile turnstile = new Turnstile();
        ConsoleView view = new ConsoleView(registry, turnstile);
        
        view.start();
    }
}