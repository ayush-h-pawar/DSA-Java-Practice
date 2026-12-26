public class AsterisksOutsideBars {

    public int countAsterisks(String s) {
        boolean insideBars = false;
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            char current = s.charAt(i);
            if (current == '|') {
                insideBars = !insideBars;
            } else if (current == '*' && !insideBars) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
