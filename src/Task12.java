import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String a = s.nextLine();

        char b = ' ';
        int max = 0;

        for(int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            int d = 0;

            for (int j = 0; j < a.length(); j++) {
                if (a.charAt(j) == c) {
                    d++;
                }
            }
            if (d > max) {
                max = d;
                b = c;
            }
        }
        System.out.println("Most frequent character: " + b);
        s.close();
    }
}
