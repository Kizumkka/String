import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter first name: ");
        String f = s.nextLine();
        System.out.print("Enter last name: ");
        String l = s.nextLine();

        String i = f.charAt(0) + "." + l.charAt(0) + ".";
        System.out.println(i.toUpperCase());
        s.close();
    }
}
