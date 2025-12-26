public class LexicographicExample {
    public static void main(String[] args) {
        String s1 = "Apple";
        String s2 = "Banana";
        String s3 = "Apply";
        String s4 = "Apple";
        String s5 = "apple"; // lowercase

        // Scenario 1: Different first letters
        printComparison(s1, s2); // Apple vs Banana

        // Scenario 2: First four letters match
        printComparison(s1, s3); // Apple vs Apply

        // Scenario 3: Exactly the same
        printComparison(s1, s4); // Apple vs Apple

        // Scenario 4: Case sensitivity (Upper vs Lower)
        printComparison(s1, s5); // Apple vs apple
    }

    public static void printComparison(String str1, String str2) {
        int result = str1.compareTo(str2);

        System.out.print("Comparing \"" + str1 + "\" and \"" + str2 + "\": ");
        
        if (result < 0) {
            System.out.println("\"" + str1 + "\" comes BEFORE \"" + str2 + "\" (Result: " + result + ")");
        } else if (result > 0) {
            System.out.println("\"" + str1 + "\" comes AFTER \"" + str2 + "\" (Result: " + result + ")");
        } else {
            System.out.println("Both strings are EQUAL.");
        }
    }
}