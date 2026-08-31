import java.util.Scanner;

/**
 * first
 */
public class first {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();

        boolean result = true;

        // Compare using charAt()
        if (s1.length() != s2.length()) {
            result = false;
        } else {
            for (int i = 0; i < s1.length(); i++) {
                if (s1.charAt(i) != s2.charAt(i)) {
                    result = false;
                    break;
                }
            }
        }

        // Compare with built-in equals()
        boolean equalsResult = s1.equals(s2);

        System.out.println("Using charAt(): " + result);
        System.out.println("Using equals(): " + equalsResult);
    }
}