public class PrimeCounter {

    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }

        boolean[] composite = new boolean[n];
        int primes = 0;
        for (int candidate = 2; candidate < n; candidate++) {
            if (composite[candidate]) {
                continue;
            }
            primes++;
            // Smaller multiples have already been marked by smaller primes.
            for (long multiple = (long) candidate * candidate; multiple < n; multiple += candidate) {
                composite[(int) multiple] = true;
            }
        }
        return primes;
    }
}

// Time Complexity: O(n log log n)
// Space Complexity: O(n)
