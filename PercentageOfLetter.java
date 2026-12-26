public class PercentageOfLetter {

    public int percentageLetter(String s, char letter) {
        int occurrences = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == letter) {
                occurrences++;
            }
        }
        return (int) (100L * occurrences / s.length());
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
