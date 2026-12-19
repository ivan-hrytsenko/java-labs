package app;

import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = AppLogger.create();
    private static final char KEY = 'K';
    private static final String SAMPLE = "sample.txt";
    private static final String ENCRYPTED = "encrypted.txt";
    private static final String DECRYPTED = "decrypted.txt";

    public static void main(String[] args) {
        LOGGER.info("Application started");
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                String choice = scanner.nextLine().trim();
                LOGGER.fine("Menu choice: " + choice);
                switch (choice) {
                    case "1" -> printResult(Task3.encrypt(SAMPLE, ENCRYPTED, KEY), "File encrypted successfully.");
                    case "2" -> printResult(Task3.decrypt(ENCRYPTED, DECRYPTED, KEY), "File decrypted successfully.");
                    case "0" -> running = false;
                    default -> {
                        LOGGER.warning("Unknown menu item: " + choice);
                        System.out.println("Unknown menu item.");
                    }
                }
            }
        }
        LOGGER.info("Application finished");
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("Menu");
        System.out.println("1. Encrypt file");
        System.out.println("2. Decrypt file");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    private static void printResult(boolean success, String successMessage) {
        System.out.println(success ? successMessage : "Operation failed. See the log for details.");
    }
}