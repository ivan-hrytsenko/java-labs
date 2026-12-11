import java.util.List;

public class Task1 {
    public static void execute(String filePath) {
        FileManager manager = new FileManager();
        List<String> lines = manager.readAllLines(filePath);

        if (lines == null) return;

        String maxLine = "";
        int maxWords = 0;

        for (String line : lines) {
            String[] words = line.trim().split("\\s+");
            if (words.length > maxWords) {
                maxWords = words.length;
                maxLine = line;
            }
        }

        System.out.println("Line with max words (" + maxWords + " words):");
        System.out.println(maxLine);
    }
}