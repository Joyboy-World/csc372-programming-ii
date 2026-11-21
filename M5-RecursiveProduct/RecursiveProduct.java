import java.util.Arrays;
import java.util.Scanner;

/**
 * Reads five numbers from the user and computes their product recursively.
 */
public class RecursiveProduct {

    private static final int COUNT = 5;

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[COUNT];

        readNumbers(input, numbers, 0);
        System.out.println("Numbers entered: " + Arrays.toString(numbers));
        System.out.println("Product: " + product(numbers, 0));

        input.close();
    }

    private static void readNumbers(Scanner input, double[] numbers, int index) {
        if (index == numbers.length) {
            return;
        }
        System.out.print("Enter number " + (index + 1) + " of " + numbers.length + ": ");
        while (!input.hasNextDouble()) {
            System.out.print("That is not a number. Try again: ");
            input.next();
        }
        numbers[index] = input.nextDouble();
        readNumbers(input, numbers, index + 1);
    }

    static double product(double[] numbers, int index) {
        if (index == numbers.length) {
            return 1;
        }
        return numbers[index] * product(numbers, index + 1);
    }
}
