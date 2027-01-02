
public class LongestWord {
    public static void main(String[] args) {

        String str = "Java programming is very interesting";

        String[] words = str.split("\\s+");

        String longest = "";

        for (String word : words) {
            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Original String: " + str);
        System.out.println("Longest Word: " + longest);
        System.out.println("Length: " + longest.length());
    }
}
