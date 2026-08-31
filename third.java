
import java.util.Scanner;

public class third {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        String result = "";
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch >= 'a' || ch <= 'z') {
                ch = (char)(ch-32);
                result += ch;
            }
        }
        System.out.println(result);
    }
}
