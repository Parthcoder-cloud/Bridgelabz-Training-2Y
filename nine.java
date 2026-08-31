import java.util.Scanner;

public class nine {

    // Find starting and ending index without trim()
    public static int[] findTrimIndex(String str) {

        int start = 0;
        int end = 0;

        // Find length without length()
        int n = 0;
        try {
            while (true) {
                str.charAt(n);
                n++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }

        // Find first non-space character
        while (start < n && str.charAt(start) == ' ') {
            start++;
        }

        // Find last non-space character
        end = n - 1;

        while (end >= 0 && str.charAt(end) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    // Create substring using charAt()
    public static String mySubstring(String str, int start, int end) {

        String result = "";

        for (int i = start; i <= end; i++) {
            result = result + str.charAt(i);
        }

        return result;
    }

    // Compare two strings using charAt()
    public static boolean compareStrings(String s1, String s2) {

        int n1 = 0;
        int n2 = 0;

        try {
            while (true) {
                s1.charAt(n1);
                n1++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }

        try {
            while (true) {
                s2.charAt(n2);
                n2++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }

        if (n1 != n2) {
            return false;
        }

        for (int i = 0; i < n1; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String str = sc.nextLine();

        int index[] = findTrimIndex(str);

        String result1 = mySubstring(str, index[0], index[1]);

        String result2 = str.trim();

        System.out.println("User-defined trim: [" + result1 + "]");
        System.out.println("Built-in trim:      [" + result2 + "]");

        boolean result = compareStrings(result1, result2);

        System.out.println("Both results are same: " + result);
    }
}