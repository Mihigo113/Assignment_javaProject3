import java.util.Scanner;

public class Question23 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String password = "";

        while (!password.equals("Java123")) {
            System.out.print("Enter password: ");
            password = input.nextLine();

            if (!password.equals("Java123")) {
                System.out.println("Wrong password. Try again.");
            }
        }

        System.out.println("Correct password! Access granted.");

        input.close();
    }
}