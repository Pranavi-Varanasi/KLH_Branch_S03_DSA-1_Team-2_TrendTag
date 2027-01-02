import java.util.HashMap;
import java.util.Map;

public class TagFrequency {
    static long operations = 0;

    // Time O(n^2). Ties go to the alphabetically smaller tag. Returns null if there are no tags.
    static String mostUsedBrute(String[] tags) {
        String best = null;
        int bestCount = 0;
        for (String a : tags) {
            int count = 0;
            for (String b : tags) {
                operations++;
                if (a.equals(b)) count++;
            }
            if (count > bestCount  (count == bestCount && a.compareTo(best) < 0)) {
                best = a;
                bestCount = count;
            }
        }
        return best;
    }

    static Map<String, Integer> count(String[] tags) {
        Map<String, Integer> counts = new HashMap<>();
        for (String t : tags) {
            operations++;
            counts.merge(t, 1, Integer::sum);
        }
        return counts;
    }

    // Average time O(n)
    static String mostUsed(String[] tags) {
        String best = null;
        int bestCount = 0;
        for (Map.Entry<String, Integer> e : count(tags).entrySet()) {
            int c = e.getValue();
            if (c > bestCount  (c == bestCount && e.getKey().compareTo(best) < 0)) {
                best = e.getKey();
                bestCount = c;
            }
        }
        return best;
    }

    public static void main(String[] args) {
        String[] tags = {"dsa", "java", "dsa", "klh", "dsa", "java"};
        System.out.println(mostUsedBrute(tags));
        System.out.println(mostUsed(tags));
    }
}