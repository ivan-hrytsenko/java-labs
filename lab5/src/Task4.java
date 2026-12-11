import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URI;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Task4 {
    public static void execute(String urlString) {
        TagReport report = new TagReport();
        try {
            URL url = URI.create(urlString).toURL();
            BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream()));
            
            StringBuilder html = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                html.append(line).append("\n");
            }
            reader.close();

            Pattern pattern = Pattern.compile("<([a-zA-Z0-9]+)[^>]*>");
            Matcher matcher = pattern.matcher(html.toString());

            while (matcher.find()) {
                report.addTag(matcher.group(1).toLowerCase());
            }

            FileManager fm = new FileManager();
            String savePath = "lab5/tag_report.dat";
            fm.saveObject(savePath, report);

            TagReport loadedReport = (TagReport) fm.loadObject(savePath);

            if (loadedReport != null) {
                System.out.println("\n--- Tags in Lexicographical Order ---");
                for (Map.Entry<String, Integer> entry : loadedReport.getTags().entrySet()) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }

                System.out.println("\n--- Tags by Frequency (Ascending) ---");
                List<Map.Entry<String, Integer>> list = new ArrayList<>(loadedReport.getTags().entrySet());
                list.sort(new Comparator<Map.Entry<String, Integer>>() {
                    @Override
                    public int compare(Map.Entry<String, Integer> o1, Map.Entry<String, Integer> o2) {
                        return o1.getValue().compareTo(o2.getValue());
                    }
                });

                for (Map.Entry<String, Integer> entry : list) {
                    System.out.println(entry.getKey() + ": " + entry.getValue());
                }
            }

        } catch (Exception e) {
            System.out.println("Error processing URL: " + e.getMessage());
        }
    }
}