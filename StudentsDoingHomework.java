public class StudentsDoingHomework {

    public int busyStudent(int[] startTime, int[] endTime, int queryTime) {
        int busy = 0;
        for (int i = 0; i < startTime.length; i++) {
            if (startTime[i] <= queryTime && queryTime <= endTime[i]) {
                busy++;
            }
        }
        return busy;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
