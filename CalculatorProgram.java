import java.util.Scanner;

class Calculator {

    int num1, num2;

    // Constructor
    Calculator(int a, int b) {
        num1 = a;
        num2 = b;
    }

    void add() {
        System.out.println("Addition = " + (num1 + num2));
    }

    void subtract() {
        System.out.println("Subtraction = " + (num1 - num2));
    }

    void multiply() {
        System.out.println("Multiplication = " + (num1 * num2));
    }

    void divide() {
        if (num2 != 0)
            System.out.println("Division = " + (num1 / num2));
        else
            System.out.println("Cannot divide by zero");
    }

    // MAIN METHOD (Important)
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int a = sc.nextInt();

        System.out.print("Enter second number: ");
        int b = sc.nextInt();

        Calculator obj = new Calculator(a, b);

        System.out.println("Choose Operation:");
        System.out.println("1.Add");
        System.out.println("2.Subtract");
        System.out.println("3.Multiply");
        System.out.println("4.Divide");

        int choice = sc.nextInt();

        switch(choice) {
            case 1:
                obj.add();
                break;
            case 2:
                obj.subtract();
                break;
            case 3:
                obj.multiply();
                break;
            case 4:
                obj.divide();
                break;
            default:
                System.out.println("Invalid Choice");
        }

        sc.close();
    }
}