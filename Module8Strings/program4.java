package Module8Strings;

public class program4 {
    public static void main(String[] args) {
        // Input string
        String input = "Hello World Java Program";

        // Replace spaces with %20
        String output = input.replace(" ", "%20");

        // Print the result
        System.out.println("Original String: " + input);
        System.out.println("Modified String: " + output);
    }
}
