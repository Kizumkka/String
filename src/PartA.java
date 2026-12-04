import java.util.Scanner;

public class PartA {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter password: ");
        String a = s.nextLine();

        // b = has upper, c = has lower, d = has digit
        boolean b = false;
        boolean c = false;
        boolean d = false;

        if (a.length() >= 8) {
            for (int i = 0; i < a.length(); i++) {
                char e = a.charAt(i);
                if (e >= 'A' && e <= 'Z') {
                    b = true;
                } else if (e >= 'a' && e <= 'z') {
                    c = true;
                } else if (e >= '0' && e <= '9') {
                    d = true;
                }
            }
        }
        if (b && c && d) {
            System.out.println("Strong password");
        } else {
            System.out.println("Weak password");
        }
        s.close();
    }
}