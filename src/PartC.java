import java.util.Scanner;

public class PartC {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String a = s.nextLine();

        String b = "";
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);

            if (b.indexOf(c) == -1) {
                int d = 0;
                for (int j = 0; j < a.length(); j++) {
                    if (a.charAt(j) == c) {
                        d++;
                    }
                }
                System.out.print(c + ":" + d + " ");
                b += c;
            }
        }
        System.out.println();
        s.close();
    }
}