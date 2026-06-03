
import java.util.Scanner;

public class TypeCastingExample {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Double to int
        System.out.print("Enter a double value: ");
        double doubleValue = s.nextDouble();
        int intValue = (int) doubleValue;

        // Int to double
        System.out.print("Enter an integer value: ");
        int number = s.nextInt();
        double convertedDouble = (double) number;

        System.out.println("Original double value: " + doubleValue);
        System.out.println("Double cast to int: " + intValue);

        System.out.println("Original int value: " + number);
        System.out.println("Int cast to double: " + convertedDouble);
    }
}