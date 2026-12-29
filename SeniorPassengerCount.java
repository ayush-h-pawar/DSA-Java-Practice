public class SeniorPassengerCount {

    public int countSeniors(String[] details) {
        int seniors = 0;
        for (String passenger : details) {
            // The two age digits follow the phone number and gender field.
            int age = 10 * (passenger.charAt(11) - '0') + passenger.charAt(12) - '0';
            if (age > 60) {
                seniors++;
            }
        }
        return seniors;
    }
}

// Time Complexity: O(n)
// Space Complexity: O(1)
