package Module8Strings;

public class program2 {
    public static void main(String[] args) {
        String sentence = "Hello World Java Program";

        // Split the sentence into words
        String[] words = sentence.split(" ");

        // Reverse each word
        StringBuilder result = new StringBuilder();
        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            result.append(reversedWord.reverse().toString()).append(" ");
        }

        // Print the final output
        System.out.println("Original Sentence: " + sentence);
        System.out.println("Reversed Words Sentence: " + result.toString().trim());
    }
}
