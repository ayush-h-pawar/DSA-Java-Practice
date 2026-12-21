public class StudentsUnableToEat {

    public int countStudents(int[] students, int[] sandwiches) {
        int[] preferences = new int[2];
        for (int student : students) {
            preferences[student]++;
        }
        for (int sandwich : sandwiches) {
            // The queue stalls if nobody wants the sandwich on top.
            if (preferences[sandwich] == 0) {
                break;
            }
            preferences[sandwich]--;
        }
        return preferences[0] + preferences[1];
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
