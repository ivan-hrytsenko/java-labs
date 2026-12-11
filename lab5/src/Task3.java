import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

public class Task3 {
    public static void encrypt(String inputFile, String outputFile, char key) {
        try (Reader reader = new FileReader(inputFile);
             CipherWriter writer = new CipherWriter(new FileWriter(outputFile), key)) {
            int c;
            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
            System.out.println("Encryption successful. Saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("Encryption error: " + e.getMessage());
        }
    }

    public static void decrypt(String inputFile, String outputFile, char key) {
        try (CipherReader reader = new CipherReader(new FileReader(inputFile), key);
             Writer writer = new FileWriter(outputFile)) {
            int c;
            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
            System.out.println("Decryption successful. Saved to " + outputFile);
        } catch (IOException e) {
            System.out.println("Decryption error: " + e.getMessage());
        }
    }
}