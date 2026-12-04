import java.util.Scanner;

public class Task11 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String a = s.nextLine();

        int b = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != ' ' && (i == 0 || a.charAt(i - 1) == ' ')) {
                b++;
            }
        }
        System.out.println("Word count: " + b);
        s.close();
    }
}
