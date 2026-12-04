import java.util.Scanner;

public class PartB {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter uppercase text: ");
        String a = s.nextLine();

        String b = "";
        for (int i = 0; i < a.length(); i++) {
            char c = a.charAt(i);
            if (c == 'Z') {
                b += 'A';
            } else if (c >= 'A' && c < 'Z') {
                b += (char) (c + 1);
            } else {
                b += c;
            }
        }
        System.out.println("Encoded: " + b);
        s.close();
    }
}
