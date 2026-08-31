import java.util.Scanner;

public class fifth {

    // User-defined method
    public static int findLength(String s) {

        int count = 0;

        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            // Exception means we reached the end of the string
        }

        return count;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String s1 = sc.next();

        // User-defined method
        int result1 = findLength(s1);

        // Built-in length() method
        int result2 = s1.length();

        System.out.println("Length using user-defined method: " + result1);
        System.out.println("Length using built-in length(): " + result2);
    }
}