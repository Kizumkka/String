import java.util.Scanner;

public class Task10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter a word: ");
        String a = s.nextLine();

        String b = "";
        for (int i = a.length() - 1; i >= 0; i--) {
            b += a.charAt(i);
        }

        if (a.equalsIgnoreCase(b)) {
            System.out.println("Palindrome");
        }else{
            System.out.println("Not a palindrome");
        }
        s.close();
    }
}
