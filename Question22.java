import java.util.Scanner;

public class Question22 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int number;
        int sum = 0;

        System.out.println("Enter numbers (enter 0 to stop):");

        number = input.nextInt();

        while (number != 0) {
            sum = sum + number;

            number = input.nextInt();
        }

        System.out.println("Total sum: " + sum);

        input.close();
    }
}