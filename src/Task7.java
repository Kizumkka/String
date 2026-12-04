import java.util.Scanner;

public class Task7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String a = s.nextLine().toLowerCase();

        int b = 0;
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                b++;
            }
        }
        System.out.println("Vowels: " + b);
        s.close();
    }
}
