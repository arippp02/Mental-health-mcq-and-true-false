import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Creator:  Nuaim Nuqman bin Arman (100214) 
 * Testers: Cyndelyn Devung Elisa (97337), Mary Natasha anak Atar (99631), Muhammad Arif bin Saji (99895)
 */

public class ScoreStorage {
    private static final String FILE_PATH = "scores.txt";

    public static void saveScore(String userName, int score) {
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date());
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(userName + "," + score + "," + timestamp);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> loadScores() {
        List<String> scores = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                scores.add(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return scores;
    }
}
