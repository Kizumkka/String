import java.util.Scanner;

public class Task2 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter username: ");
        String u = s.nextLine();

        boolean isValid = u.length() >= 5 && !u.contains(" ");
        System.out.println("Valid username: " + isValid);
        s.close();
    }
}
