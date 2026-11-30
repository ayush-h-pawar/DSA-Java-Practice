public class CountNumberOfTeams {

    // Soldier ratings are distinct, and each team contains three soldiers in index order.
    public int numTeams(int[] rating) {
        int teams = 0;
        for (int middle = 1; middle < rating.length - 1; middle++) {
            int smallerOnLeft = 0;
            for (int left = 0; left < middle; left++) {
                if (rating[left] < rating[middle]) {
                    smallerOnLeft++;
                }
            }

            int smallerOnRight = 0;
            for (int right = middle + 1; right < rating.length; right++) {
                if (rating[right] < rating[middle]) {
                    smallerOnRight++;
                }
            }

            int largerOnLeft = middle - smallerOnLeft;
            int largerOnRight = rating.length - middle - 1 - smallerOnRight;
            teams += smallerOnLeft * largerOnRight + largerOnLeft * smallerOnRight;
        }
        return teams;
    }
}

// Time Complexity: O(n^2)
// Space Complexity: O(1)
