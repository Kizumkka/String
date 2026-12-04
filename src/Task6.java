import java.sql.SQLOutput;
import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String a = s.nextLine();

        if (a.length() >= 4) {
            String b = a.substring(0, 3);
            String c = a.substring(a.length() - 2);
            System.out.println("First 3: " + b);
            System.out.println("Last 2: " + c);
        }else{
            System.out.println("Word is too short.");
        }
        s.close();
    }
}
