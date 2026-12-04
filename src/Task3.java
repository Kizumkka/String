import jdk.swing.interop.SwingInterOpUtils;

import java.util.Scanner;

public class Task3 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Email: ");
        String e = s.nextLine();

        if (e.endsWith("@university.edu")) {
            System.out.println("Valid university email");
        }else{
            System.out.println("Invalid email");
        }
        s.close();
    }
}
