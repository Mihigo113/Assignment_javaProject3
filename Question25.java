import java.util.Scanner;

public class Question25 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Exit");

            System.out.print("Choose an option: ");
            choice = input.nextInt();

            if (choice >= 1 && choice <= 3) {
                System.out.print("Enter first number: ");
                double num1 = input.nextDouble();

                System.out.print("Enter second number: ");
                double num2 = input.nextDouble();

                switch (choice) {
                    case 1:
                        System.out.println("Result: " + (num1 + num2));
                        break;

                    case 2:
                        System.out.println("Result: " + (num1 - num2));
                        break;

                    case 3:
                        System.out.println("Result: " + (num1 * num2));
                        break;
                }

            } else if (choice == 4) {
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option. Try again.");
            }

        } while (choice != 4);

        input.close();
    }
}