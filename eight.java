import java.util.Scanner;

public class eight {

    // Method 1: Check character type
    public static String checkCharacter(char ch) {

        // Convert uppercase to lowercase using ASCII
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }

        // Check vowel
        if (ch == 'a' || ch == 'e' || ch == 'i' ||
            ch == 'o' || ch == 'u') {
            return "Vowel";
        }

        // Check consonant
        if (ch >= 'a' && ch <= 'z') {
            return "Consonant";
        }

        // Not a letter
        return "Not a Letter";
    }

    // Method 2: Find vowels and consonants
    public static String[][] findVowelsConsonants(String str) {

        int n = 0;

        // Find length without using length()
        try {
            while (true) {
                str.charAt(n);
                n++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }

        String result[][] = new String[n][2];

        for (int i = 0; i < n; i++) {

            char ch = str.charAt(i);

            result[i][0] = String.valueOf(ch);
            result[i][1] = checkCharacter(ch);
        }

        return result;
    }

    // Method 3: Display 2D array in tabular format
    public static void display(String result[][]) {

        System.out.println("--------------------------------");
        System.out.printf("%-10s %-15s%n", "Character", "Type");
        System.out.println("--------------------------------");

        for (int i = 0; i < result.length; i++) {

            System.out.printf("%-10s %-15s%n",
                    result[i][0], result[i][1]);
        }

        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String str = sc.nextLine();

        String result[][] = findVowelsConsonants(str);

        display(result);
    }
}