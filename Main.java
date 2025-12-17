import java.util.Scanner;
public class Main {
    public static void main(String[] args)

    {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your first number: ");

        int number1 = scanner.nextInt();
        scanner.nextLine();

        //System.out.println(number1);
        System.out.print("Enter your Calculation Symbol (+, -, *, /): ");

        char symbol = scanner.nextLine().charAt(0);


        System.out.print("Enter your Second Number: ");

        int number2 = scanner.nextInt();


        //System.out.println(number2);

        int total = 0;
        if (symbol == '+') {
            total = number1 + number2;
            System.out.println("The Total is: " + total);

        } else if (symbol == '-') {
            total = number1 - number2;
            System.out.println("The Total is: " + total);

        } else if (symbol == '*') {
            total = number1 * number2;
            System.out.println("The Total is: " + total);

        } else if (symbol == '/') {
            total = number1 / number2;
            System.out.println("The Total is: " + total);

        } else {
            System.out.println("Calculation symbol was wrong");
        }
        scanner.close();
    }
}