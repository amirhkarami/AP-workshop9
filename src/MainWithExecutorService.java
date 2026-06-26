import java.io.File;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
public class MainWithExecutorService {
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
        int poolSize = Math.min(files.length, Runtime.getRuntime().availableProcessors() * 2);
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        long start = System.currentTimeMillis();
        for (File file : files) {
            executor.submit(new FileWordProcessor(file.getPath(), statistics));
        }
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
        long elapsed = System.currentTimeMillis() - start;
        System.out.println("\nAll " + files.length + " files processed in " + elapsed +
                " ms using ExecutorService.\n");
        MainWithThreads.showMenu(statistics);
    }
}
