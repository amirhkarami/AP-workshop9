import java.io.File;
import java.util.Scanner;
public class MainWithThreads {
    private static final String ASSETS_DIR = "assets";
    public static void main(String[] args) throws InterruptedException {
        File folder = new File(ASSETS_DIR);
        File[] files = folder.listFiles((dir, name) -> name.toLowerCase().endsWith(".txt"));
        if (files == null || files.length == 0) {
            System.out.println("No .txt files found in '" + ASSETS_DIR + "' folder. " +
                    "Make sure the 20 files are copied there.");
            return;
        }
        WordStatistics statistics = new WordStatistics();
        Thread[] threads = new Thread[files.length];
        long start = System.currentTimeMillis();
        for (int i = 0; i < files.length; i++) {
            FileWordProcessor processor = new FileWordProcessor(files[i].getPath(), statistics);
            threads[i] = new Thread(processor, "Thread-" + files[i].getName());
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("\nAll " + files.length + " files processed in " + elapsed +
                " ms using plain Threads.\n");
        showMenu(statistics);
    }
    static void showMenu(WordStatistics statistics) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("Word Analyzer Project - AP Lab Workshop 9");
            System.out.println("1) Words Count");
            System.out.println("2) Longest word and its length");
            System.out.println("3) Shortest word and its length");
            System.out.println("4) All words length average");
            System.out.println("5) Exit");
            System.out.print("Please input the criteria number: ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String input = scanner.nextLine().trim();
            switch (input) {
                case "1":
                    System.out.println("Total words (without repetition): " + statistics.getUniqueWordCount());
                    break;
                case "2":
                    System.out.println("Longest word: \"" + statistics.getLongestWord() +
                            "\" (length: " + statistics.getLongestWordLength() + ")");
                    break;
                case "3":
                    System.out.println("Shortest word: \"" + statistics.getShortestWord() +
                            "\" (length: " + statistics.getShortestWordLength() + ")");
                    break;
                case "4":
                    System.out.printf("Average word length: %.4f%n", statistics.getAverageWordLength());
                    break;
                case "5":
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid option, please enter a number between 1 and 5.");
            }
            System.out.println();
        }
    }
}
