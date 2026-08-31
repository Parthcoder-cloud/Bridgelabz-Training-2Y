import java.util.Scanner;

public class six {

    public static int findLength(String str) {

        int count = 0;

        try {
            while (true) {
                str.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }

        return count;
    }

    public static String[] mySplit(String str) {

        int n = findLength(str);

        int wordCount = 1;

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == ' ') {
                wordCount++;
            }
        }

        int spaceIndex[] = new int[wordCount - 1];

        int index = 0;

        for (int i = 0; i < n; i++) {
            if (str.charAt(i) == ' ') {
                spaceIndex[index] = i;
                index++;
            }
        }

        String words[] = new String[wordCount];

        if (wordCount == 1) {
            words[0] = str;
            return words;
        }

        words[0] = "";

        for (int i = 0; i < spaceIndex[0]; i++) {
            words[0] = words[0] + str.charAt(i);
        }

        for (int i = 1; i < wordCount - 1; i++) {

            words[i] = "";

            for (int j = spaceIndex[i - 1] + 1;
                 j < spaceIndex[i];
                 j++) {

                words[i] = words[i] + str.charAt(j);
            }
        }

        words[wordCount - 1] = "";

        for (int i = spaceIndex[wordCount - 2] + 1; i < n; i++) {
            words[wordCount - 1] =
                    words[wordCount - 1] + str.charAt(i);
        }

        return words;
    }

    public static boolean compareArrays(String arr1[], String arr2[]) {

        if (arr1.length != arr2.length) {
            return false;
        }

        for (int i = 0; i < arr1.length; i++) {

            if (!arr1[i].equals(arr2[i])) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter text:");
        String text = sc.nextLine();

        String result1[] = mySplit(text);

        String result2[] = text.split(" ");

        System.out.println("\nUsing User-Defined Method:");

        for (int i = 0; i < result1.length; i++) {
            System.out.println(result1[i]);
        }

        System.out.println("\nUsing Built-in split() Method:");

        for (int i = 0; i < result2.length; i++) {
            System.out.println(result2[i]);
        }

        boolean result = compareArrays(result1, result2);

        System.out.println("\nBoth results are same: " + result);
    }
}