public class EmployeesMeetingTarget {

    public int numberOfEmployeesWhoMetTarget(int[] hours, int target) {
        int count = 0;
        for (int worked : hours) {
            if (worked >= target) {
                count++;
            }
        }
        return count;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
