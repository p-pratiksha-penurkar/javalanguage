import java.util.Scanner;

public class BasicArithmetic {
    public static void main(String[] args) {
        // Create a Scanner object to read input
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        // Performing basic operations
        double sum = num1 + num2;        // Addition
        double difference = num1 - num2; // Subtraction
        double product = num1 * num2;    // Multiplication
        double quotient = num1 / num2;   // Division
        double remainder = num1 % num2;  // Modulus (remainder)

        // Displaying results
        System.out.println("\nResults:");
        System.out.println(num1 + " + " + num2 + " = " + sum);
        System.out.println(num1 + " - " + num2 + " = " + difference);
        System.out.println(num1 + " * " + num2 + " = " + product);
        System.out.println(num1 + " / " + num2 + " = " + quotient);
        System.out.println(num1 + " % " + num2 + " = " + remainder);

        input.close();
    }
}
