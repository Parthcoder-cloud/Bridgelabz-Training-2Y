import java.util.Scanner;

public class eleven {

    // Computer choice
    public static String computerChoice() {

        int choice = (int)(Math.random() * 3);

        if (choice == 0) {
            return "Rock";
        } 
        else if (choice == 1) {
            return "Paper";
        } 
        else {
            return "Scissors";
        }
    }

    // Find winner
    public static String findWinner(String user, String computer) {

        if (user.equals(computer)) {
            return "Draw";
        }

        if (user.equals("Rock") && computer.equals("Scissors")) {
            return "User";
        }

        if (user.equals("Paper") && computer.equals("Rock")) {
            return "User";
        }

        if (user.equals("Scissors") && computer.equals("Paper")) {
            return "User";
        }

        return "Computer";
    }

    // Calculate statistics
    public static String[][] calculateStats(int userWins, int computerWins, int draws, int games) {

        double userPercentage = ((double) userWins / games) * 100;
        double computerPercentage = ((double) computerWins / games) * 100;

        String result[][] = new String[3][3];

        result[0][0] = "User";
        result[0][1] = String.valueOf(userWins);
        result[0][2] = String.format("%.2f%%", userPercentage);

        result[1][0] = "Computer";
        result[1][1] = String.valueOf(computerWins);
        result[1][2] = String.format("%.2f%%", computerPercentage);

        result[2][0] = "Draw";
        result[2][1] = String.valueOf(draws);
        result[2][2] = String.format("%.2f%%", ((double) draws / games) * 100);

        return result;
    }

    // Display results
    public static void display(String[][] games, String[][] stats) {

        System.out.println("\nGame Results");
        System.out.println("---------------------------------------------");
        System.out.printf("%-8s %-12s %-12s %-12s%n",
                "Game", "User", "Computer", "Winner");
        System.out.println("---------------------------------------------");

        for (int i = 0; i < games.length; i++) {
            System.out.printf("%-8s %-12s %-12s %-12s%n",
                    games[i][0], games[i][1], games[i][2], games[i][3]);
        }

        System.out.println("\nStatistics");
        System.out.println("--------------------------------");
        System.out.printf("%-12s %-10s %-12s%n",
                "Player", "Wins", "Percentage");
        System.out.println("--------------------------------");

        for (int i = 0; i < stats.length; i++) {
            System.out.printf("%-12s %-10s %-12s%n",
                    stats[i][0], stats[i][1], stats[i][2]);
        }

        System.out.println("--------------------------------");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number of games:");
        int games = sc.nextInt();

        String result[][] = new String[games][4];

        int userWins = 0;
        int computerWins = 0;
        int draws = 0;

        for (int i = 0; i < games; i++) {

            System.out.println("\nGame " + (i + 1));
            System.out.println("Enter Rock, Paper or Scissors:");

            String user = sc.next();

            String computer = computerChoice();

            String winner = findWinner(user, computer);

            if (winner.equals("User")) {
                userWins++;
            } 
            else if (winner.equals("Computer")) {
                computerWins++;
            } 
            else {
                draws++;
            }

            result[i][0] = String.valueOf(i + 1);
            result[i][1] = user;
            result[i][2] = computer;
            result[i][3] = winner;
        }

        String stats[][] =
                calculateStats(userWins, computerWins, draws, games);

        display(result, stats);
    }
}