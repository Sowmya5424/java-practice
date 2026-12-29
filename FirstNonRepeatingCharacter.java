
public class FirstNonRepeatingCharacter {
    public static void main(String[] args) {

        String str = "swiss";

        int[] frequency = new int[256];

        // Count character frequencies
        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }

        // Find first non-repeating character
        boolean found = false;

        for (int i = 0; i < str.length(); i++) {

            if (frequency[str.charAt(i)] == 1) {
                System.out.println(
                    "First Non-Repeating Character: " + str.charAt(i)
                );
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Non-Repeating Character Found");
        }
    }
}
