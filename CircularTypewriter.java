public class CircularTypewriter {

    // The pointer starts at 'a', and the word contains lowercase English letters.
    public int minTimeToType(String word) {
        int time = word.length();
        char previous = 'a';
        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            int distance = Math.abs(current - previous);
            time += Math.min(distance, 26 - distance);
            previous = current;
        }
        return time;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
