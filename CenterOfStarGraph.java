public class CenterOfStarGraph {

    // A star with at least three vertices has at least two edges.
    public int findCenter(int[][] edges) {
        int endpoint = edges[0][0];
        int[] next = edges[1];
        return endpoint == next[0] || endpoint == next[1] ? endpoint : edges[0][1];
    }
}

// Time Complexity: O(1)
// Space Complexity: O(1)
