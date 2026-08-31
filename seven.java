
import java.util.Scanner;

public class seven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1 = sc.nextLine();
        int countv = 0;
        int countc = 0;
        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                countv++;
            }
            else{
                countc++;
            }
        }
        System.out.println("Vowels : - "+countv);
        System.out.println("Consonants : - "+countc);
    }
}
