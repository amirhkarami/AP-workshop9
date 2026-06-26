import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class WordStatistics {
    private final Set<String> uniqueWords = ConcurrentHashMap.newKeySet();
    private final AtomicLong totalWordCount = new AtomicLong(0);
    private final AtomicLong totalLength = new AtomicLong(0);
    private final Object longestLock = new Object();
    private String longestWord = "";

    private final Object shortestLock = new Object();
    private String shortestWord = null;
    public void addWord(String rawWord) {
        if (rawWord == null) {
            return;
        }
        String word = rawWord.trim();
        if (word.isEmpty()) {
            return;
        }

        uniqueWords.add(word);
        totalWordCount.incrementAndGet();
        totalLength.addAndGet(word.length());

        synchronized (longestLock) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        synchronized (shortestLock) {
            if (shortestWord == null || word.length() < shortestWord.length()) {
                shortestWord = word;
            }
        }
    }

    public int getUniqueWordCount() {
        return uniqueWords.size();
    }

    public String getLongestWord() {
        synchronized (longestLock) {
            return longestWord;
        }
    }

    public int getLongestWordLength() {
        synchronized (longestLock) {
            return longestWord.length();
        }
    }

    public String getShortestWord() {
        synchronized (shortestLock) {
            return shortestWord == null ? "" : shortestWord;
        }
    }

    public int getShortestWordLength() {
        synchronized (shortestLock) {
            return shortestWord == null ? 0 : shortestWord.length();
        }
    }

    public double getAverageWordLength() {
        long count = totalWordCount.get();
        if (count == 0) {
            return 0.0;
        }
        return (double) totalLength.get() / count;
    }

    public long getTotalWordCountWithRepetition() {
        return totalWordCount.get();
    }
}
