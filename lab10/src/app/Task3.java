package app;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Task3 {
    private static final Logger LOGGER = LogManager.getLogger(Task3.class);

    public static boolean encrypt(String inputFile, String outputFile, char key) {
        LOGGER.debug("Encrypting " + inputFile + " to " + outputFile);
        LOGGER.trace("Key code: " + (int) key);
        try (Reader reader = new FileReader(inputFile);
             CipherWriter writer = new CipherWriter(new FileWriter(outputFile), key)) {
            int c;
            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
            LOGGER.info("Encryption successful: " + outputFile);
            return true;
        } catch (IOException e) {
            LOGGER.error("Encryption failed: " + e.getMessage());
            LOGGER.debug("Stack trace", e);
            return false;
        }
    }

    public static boolean decrypt(String inputFile, String outputFile, char key) {
        LOGGER.debug("Decrypting " + inputFile + " to " + outputFile);
        try (CipherReader reader = new CipherReader(new FileReader(inputFile), key);
             Writer writer = new FileWriter(outputFile)) {
            int c;
            while ((c = reader.read()) != -1) {
                writer.write(c);
            }
            LOGGER.info("Decryption successful: " + outputFile);
            return true;
        } catch (IOException e) {
            LOGGER.error("Decryption failed: " + e.getMessage());
            LOGGER.debug("Stack trace", e);
            return false;
        }
    }
}