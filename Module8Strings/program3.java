package Module8Strings;

public class program3 {
    public static void main(String[] args) {
        String sentence = "Find the longest word in a given sentence";

        String[] words = sentence.split(" ");
        String longestWord = "";

        for (String word : words) {
            if (word.length() > longestWord.length()) {
                longestWord = word;
            }
        }

        System.out.println("Sentence: " + sentence);
        System.out.println("Longest word: " + longestWord);
    }
}
