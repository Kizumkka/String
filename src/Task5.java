import java.util.Scanner;

public class Task5 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter text: ");
        String a = s.nextLine();

        String u = a.replace("Java", "Programming");
        System.out.println(u);
        s.close();
    }
}