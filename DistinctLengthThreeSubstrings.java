public class DistinctLengthThreeSubstrings {

    public int countGoodSubstrings(String s) {
        int count = 0;
        for (int i = 2; i < s.length(); i++) {
            char first = s.charAt(i - 2);
            char middle = s.charAt(i - 1);
            char last = s.charAt(i);
            if (first != middle && middle != last && first != last) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
