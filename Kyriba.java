import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Kyriba {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.err.println("Usage: java Kyriba <input-directory> <output-file>");
            System.exit(1);
        }
        String inputDir = args[0];
        String outputFile = args[1];
        ArrayList<String> logDates = new ArrayList<>();
        try {
            File f = new File(inputDir);
            FilenameFilter filter = (f1, name) -> name.endsWith(".log");
            File[] files = f.listFiles(filter);
            if (files == null) {
                System.err.println("Not a directory: " + inputDir);
                System.exit(1);
            }
            PrintWriter f0 = new PrintWriter(new FileWriter(outputFile));
            for (File file : files) {
                try (BufferedReader br = new BufferedReader(new FileReader(file))) {
                    String line;
                    while ((line = br.readLine()) != null) {
                        String regex = "\\d{4}-\\d{2}-\\d{2}";
                        Matcher m = Pattern.compile(regex).matcher(line);
                        if (m.find()) {
                            logDates.add(m.group());
                            f0.println(line);
                        }
                    }
                }
            }
            f0.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        // Count frequencies in a single pass (O(n)) insteam of Collections.frequency in a loop(On x>2))
        Map<String, Integer> frequencyMap = new HashMap<>();
        for (String date : logDates) {
            frequencyMap.put(date, frequencyMap.getOrDefault(date, 0) + 1);
        }
        ArrayList<String> sl = new ArrayList<>();
        for (Map.Entry<String, Integer> entry : frequencyMap.entrySet()) {
            sl.add(entry.getKey() + ": " + entry.getValue());
        }
        Collections.sort(sl);
        sl.forEach(System.out::println);
    }
}
