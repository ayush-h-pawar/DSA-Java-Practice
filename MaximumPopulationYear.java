public class MaximumPopulationYear {

    // All years are in the range 1950 through 2050.
    public int maximumPopulation(int[][] logs) {
        int firstYear = 1950;
        int[] changes = new int[101];
        for (int[] log : logs) {
            changes[log[0] - firstYear]++;
            changes[log[1] - firstYear]--;
        }

        int year = firstYear;
        int population = 0;
        int maximum = 0;
        for (int i = 0; i < changes.length; i++) {
            population += changes[i];
            // Update only on an increase to keep the earliest year on ties.
            if (population > maximum) {
                maximum = population;
                year = firstYear + i;
            }
        }
        return year;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
