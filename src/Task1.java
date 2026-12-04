import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter name: ");
        String n = s.nextLine();

        if (!n.isEmpty()) {
            System.out.println("Length: " + n.length() + "\nFirst letter: " + n.charAt(0) +
                    "\nLast letter: " + n.charAt(n.length() - 1) + "\nUppercase: " + n.toUpperCase());
        }
        s.close();
    }
}