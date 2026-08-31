import java.util.Scanner;

public class Second {

    // User-defined method
    public static char[] myToCharArray(String s) {

        char arr[] = new char[s.length()];

        for (int i = 0; i < s.length(); i++) {
            arr[i] = s.charAt(i);
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter String:");
        String s1 = sc.nextLine();

        // User-defined method
        char arr1[] = myToCharArray(s1);

        // Built-in method
        char arr2[] = s1.toCharArray();

        System.out.println("Using User-Defined Method:");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }

        System.out.println();

        System.out.println("Using Built-in toCharArray():");
        for (int i = 0; i < arr2.length; i++) {
            System.out.print(arr2[i] + " ");
        }

        // Compare both arrays
        boolean same = true;

        if (arr1.length != arr2.length) {
            same = false;
        } else {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    same = false;
                    break;
                }
            }
        }

        System.out.println();
        System.out.println("Both results are same: " + same);
    }
}