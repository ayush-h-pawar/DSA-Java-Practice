public class KeyboardKeyChanges {

    // The string contains uppercase or lowercase English letters.
    public int countKeyChanges(String s) {
        int changes = 0;
        for (int i = 1; i < s.length(); i++) {
            char previous = Character.toLowerCase(s.charAt(i - 1));
            char current = Character.toLowerCase(s.charAt(i));
            if (previous != current) {
                changes++;
            }
        }
        return changes;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
