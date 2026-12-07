public class PushDominoes {

    public String pushDominoes(String dominoes) {
        char[] state = dominoes.toCharArray();
        int previous = -1;
        char leftForce = 'L';

        // Virtual outward forces handle the leading and trailing upright dominoes.
        for (int right = 0; right <= state.length; right++) {
            char rightForce = right == state.length ? 'R' : state[right];
            if (rightForce == '.') {
                continue;
            }
            if (leftForce == rightForce) {
                for (int i = previous + 1; i < right; i++) {
                    state[i] = leftForce;
                }
            } else if (leftForce == 'R') {
                for (int i = previous + 1, j = right - 1; i < j; i++, j--) {
                    state[i] = 'R';
                    state[j] = 'L';
                }
            }
            previous = right;
            leftForce = rightForce;
        }
        return new String(state);
    }
}

// Time Complexity: O(n)
// Space Complexity: O(n)
