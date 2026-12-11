public class Main {
    public static void main(String[] args) {
        System.out.println("--- Task 1: Max words in line ---");
        Task1.execute("lab5/sample.txt");

        System.out.println("\n--- Task 3: Encryption/Decryption ---");
        char key = 'K';
        Task3.encrypt("lab5/sample.txt", "lab5/encrypted.txt", key);
        Task3.decrypt("lab5/encrypted.txt", "lab5/decrypted.txt", key);

        System.out.println("\n--- Task 4: URL Tags Frequency ---");
        Task4.execute("https://example.com");
    }
}