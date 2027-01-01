public class RingsAndRods {

    // Each pair gives a color (R, G, or B) and a rod digit.
    public int countPoints(String rings) {
        int[] colors = new int[10];
        for (int i = 0; i < rings.length(); i += 2) {
            int rod = rings.charAt(i + 1) - '0';
            int bit = switch (rings.charAt(i)) {
                case 'R' -> 1;
                case 'G' -> 2;
                case 'B' -> 4;
                default -> throw new IllegalArgumentException("Unknown ring color");
            };
            colors[rod] |= bit;
        }

        int complete = 0;
        for (int mask : colors) {
            if (mask == 7) {
                complete++;
            }
        }
        return complete;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
