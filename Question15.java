
import java.util.Scanner;

public class Question15 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double total = 0;

        // Enter five test marks
        for (int i = 1; i <= 5; i++) {

            System.out.print("Enter mark " + i + ": ");
            double mark = input.nextDouble();

            total = total + mark;
        }

        // Calculate average
        double average = total / 5;

        System.out.println("Total marks: " + total);
        System.out.println("Average marks: " + average);

        input.close();
    }
}
