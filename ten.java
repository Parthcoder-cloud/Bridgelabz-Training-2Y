import java.util.Scanner;

public class ten {

    // Generate random 2-digit ages
    public static int[] generateAges(int n) {

        int ages[] = new int[n];

        for (int i = 0; i < n; i++) {
            ages[i] = (int)(Math.random() * 90) + 10;
        }

        return ages;
    }

    // Check voting eligibility
    public static String[][] checkVoting(int ages[]) {

        String result[][] = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {

            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "false";
            } 
            else if (ages[i] >= 18) {
                result[i][1] = "true";
            } 
            else {
                result[i][1] = "false";
            }
        }

        return result;
    }

    // Display table
    public static void display(String result[][]) {

        System.out.println("-----------------------------");
        System.out.printf("%-10s %-15s%n", "Age", "Can Vote");
        System.out.println("-----------------------------");

        for (int i = 0; i < result.length; i++) {
            System.out.printf("%-10s %-15s%n",
                    result[i][0], result[i][1]);
        }

        System.out.println("-----------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of students:");
        int n = sc.nextInt();

        int ages[] = generateAges(n);

        String result[][] = checkVoting(ages);

        display(result);
    }
}