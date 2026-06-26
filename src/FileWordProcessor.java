import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class FileWordProcessor implements Runnable {
    private final String filePath;
    private final WordStatistics statistics;

    public FileWordProcessor(String filePath, WordStatistics statistics) {
        this.filePath = filePath;
        this.statistics = statistics;
    }
    @Override
    public void run() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                statistics.addWord(line);
            }
            System.out.println("[" + Thread.currentThread().getName() + "] finished reading: " + filePath);
        } catch (IOException e) {
            System.err.println("Error reading file " + filePath + ": " + e.getMessage());
        }
    }
}
