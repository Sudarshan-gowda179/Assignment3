package Module8;
import java.util.LinkedHashSet;

public class program3 {
    public static void main(String[] args) {
        String input = "programming";

        // Use LinkedHashSet to maintain insertion order and remove duplicates
        LinkedHashSet<Character> set = new LinkedHashSet<>();
        for (char c : input.toCharArray()) {
            set.add(c);
        }

        // Build the result string
        StringBuilder result = new StringBuilder();
        for (char c : set) {
            result.append(c);
        }

        System.out.println("Original String: " + input);
        System.out.println("After Removing Duplicates: " + result.toString());
    }
}
