import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Module 7 Portfolio Milestone — rewrite of the Module 5 Critical Thinking program.
 * Reads five numbers and computes their product recursively.
 *
 * Changes from Module 5:
 *  1. Input validation uses try/catch on InputMismatchException (was hasNextDouble loop).
 *  2. The product is computed by divide and conquer: product(left half) * product(right half)
 *     (was a linear walk, one index per call). Recursion depth drops from n to about log2(n).
 *  3. main() only coordinates; reading, computing, and reporting live in their own methods.
 *  4. A runTests() method checks known cases, including zero and negative numbers.
 */
public class RecursiveProduct {

    private static final int COUNT = 5;

    public static void main(String[] args) {
        if (args.length > 0 && args[0].equals("--test")) {
            runTests();
            return;
        }
        try (Scanner input = new Scanner(System.in)) {
            double[] numbers = readNumbers(input, COUNT);
            printResult(numbers, product(numbers));
        }
    }

    /** Reads `count` numbers, re-prompting on any non-numeric entry. */
    static double[] readNumbers(Scanner input, int count) {
        double[] numbers = new double[count];
        for (int i = 0; i < count; i++) {
            numbers[i] = readOneNumber(input, i + 1, count);
        }
        return numbers;
    }

    /** Prompts until the user enters a valid number. */
    private static double readOneNumber(Scanner input, int position, int count) {
        while (true) {
            System.out.print("Enter number " + position + " of " + count + ": ");
            try {
                return input.nextDouble();
            } catch (InputMismatchException e) {
                String bad = input.next();   // clear the bad token or the loop never ends
                System.out.println("\"" + bad + "\" is not a number. Try again.");
            }
        }
    }

    /** Public entry point: product of the whole array. */
    static double product(double[] numbers) {
        if (numbers.length == 0) {
            return 1;   // empty product
        }
        return product(numbers, 0, numbers.length - 1);
    }

    /** Divide and conquer: split the range in half and multiply the two halves. */
    private static double product(double[] numbers, int low, int high) {
        if (low == high) {
            return numbers[low];                      // base case: one element
        }
        int mid = (low + high) / 2;
        return product(numbers, low, mid) * product(numbers, mid + 1, high);
    }

    private static void printResult(double[] numbers, double result) {
        System.out.println("Numbers entered: " + Arrays.toString(numbers));
        System.out.println("Product: " + result);
    }

    /** Known-answer tests. Run with: java RecursiveProduct --test */
    static void runTests() {
        check(new double[] {1, 2, 3, 4, 5}, 120);
        check(new double[] {2.5, 4, 1, 1, 1}, 10);
        check(new double[] {-2, 3, 1, 1, 1}, -6);
        check(new double[] {7, 0, 9, 9, 9}, 0);
        check(new double[] {-1, -1, -1, -1, -1}, -1);
        check(new double[] {42}, 42);
    }

    private static void check(double[] numbers, double expected) {
        double actual = product(numbers);
        String status = Math.abs(actual - expected) < 1e-9 ? "PASS" : "FAIL";
        System.out.println(status + "  " + Arrays.toString(numbers) + " -> " + actual
                + " (expected " + expected + ")");
    }
}
