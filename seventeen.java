import java.util.Scanner;

public class seventeen {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int n = sc.nextInt();

        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];
        String[] status = new String[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nPerson " + (i + 1));

            System.out.print("Enter weight in kg: ");
            weight[i] = sc.nextDouble();

            System.out.print("Enter height in meters: ");
            height[i] = sc.nextDouble();

            if (weight[i] <= 0 || height[i] <= 0) {
                System.out.println("Enter positive values.");
                i--;
            }
        }

        for (int i = 0; i < n; i++) {

            bmi[i] = weight[i] / (height[i] * height[i]);

            if (bmi[i] < 18.5) {
                status[i] = "Underweight";
            } 
            else if (bmi[i] < 25) {
                status[i] = "Normal";
            } 
            else if (bmi[i] < 30) {
                status[i] = "Overweight";
            } 
            else {
                status[i] = "Obese";
            }
        }

        System.out.println("\n------------------------------------------------");
        System.out.printf("%-10s %-10s %-10s %-15s%n",
                "Height", "Weight", "BMI", "Status");
        System.out.println("------------------------------------------------");

        for (int i = 0; i < n; i++) {

            System.out.printf("%-10.2f %-10.2f %-10.2f %-15s%n",
                    height[i], weight[i], bmi[i], status[i]);
        }

        System.out.println("------------------------------------------------");
    }
}