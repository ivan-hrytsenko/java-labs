package app;

import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Scanner;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Main {
    private static final Logger LOGGER = LogManager.getLogger(Main.class);
    private static final char KEY = 'K';
    private static final String SAMPLE = "sample.txt";
    private static final String ENCRYPTED = "encrypted.txt";
    private static final String DECRYPTED = "decrypted.txt";

    private static ResourceBundle bundle = loadBundle("en");

    public static void main(String[] args) {
        LOGGER.info("Application started");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                LOGGER.debug("Menu choice: " + choice);
                switch (choice) {
                    case "1" -> printResult(Task3.encrypt(SAMPLE, ENCRYPTED, KEY), "result.encrypted");
                    case "2" -> printResult(Task3.decrypt(ENCRYPTED, DECRYPTED, KEY), "result.decrypted");
                    case "3" -> chooseLanguage(scanner);
                    case "0" -> running = false;
                    default -> {
                        LOGGER.warn("Unknown menu item: " + choice);
                        System.out.println(bundle.getString("result.unknown"));
                    }
                }
            }
        }
        LOGGER.info("Application finished");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(bundle.getString("menu.title"));
        System.out.println(bundle.getString("menu.encrypt"));
        System.out.println(bundle.getString("menu.decrypt"));
        System.out.println(bundle.getString("menu.language"));
        System.out.println(bundle.getString("menu.exit"));
        System.out.print(bundle.getString("menu.prompt") + " ");
    }

    private static void printResult(boolean success, String successKey) {
        System.out.println(bundle.getString(success ? successKey : "result.error"));
    }

    private static void chooseLanguage(Scanner scanner) {
        System.out.println(bundle.getString("language.title"));
        System.out.println(bundle.getString("language.english"));
        System.out.println(bundle.getString("language.ukrainian"));
        System.out.println(bundle.getString("language.german"));
        System.out.print(bundle.getString("menu.prompt") + " ");
        String choice = scanner.nextLine().trim();
        switch (choice) {
            case "1" -> bundle = loadBundle("en");
            case "2" -> bundle = loadBundle("uk");
            case "3" -> bundle = loadBundle("de");
            default -> {
                LOGGER.warn("Unknown language item: " + choice);
                System.out.println(bundle.getString("result.unknown"));
                return;
            }
        }
        LOGGER.info("Language changed to " + bundle.getLocale());
        System.out.println(bundle.getString("language.changed"));
    }

    private static ResourceBundle loadBundle(String language) {
        return ResourceBundle.getBundle("location.messages", Locale.of(language));
    }
}