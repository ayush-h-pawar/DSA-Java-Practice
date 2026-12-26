import java.util.List;

public class ItemsMatchingRule {

    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int field = switch (ruleKey) {
            case "type" -> 0;
            case "color" -> 1;
            case "name" -> 2;
            default -> throw new IllegalArgumentException("Unknown rule key");
        };

        int matches = 0;
        for (List<String> item : items) {
            if (ruleValue.equals(item.get(field))) {
                matches++;
            }
        }
        return matches;
    }
}

// Time Complexity: O(n * m), where m is the rule value length plus one
// Space Complexity: O(1)
