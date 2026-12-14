public class BaseSevenConverter {

    public String convertToBase7(int num) {
        long remaining = Math.abs((long) num);
        StringBuilder digits = new StringBuilder();
        do {
            digits.append(remaining % 7);
            remaining /= 7;
        } while (remaining != 0);

        if (num < 0) {
            digits.append('-');
        }
        return digits.reverse().toString();
    }
}

// Time Complexity: O(log(|num| + 2))
// Space Complexity: O(log(|num| + 2))
