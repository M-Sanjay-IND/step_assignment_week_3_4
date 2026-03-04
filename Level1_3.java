import java.util.Scanner;

public class Level1_3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int number1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int number2 = input.nextInt();
        System.out.print("Enter 3rd number: ");
        int number3 = input.nextInt();
        input.close();
        Boolean first = false;
        Boolean second = false;
        Boolean third = false;
        if (number1 > number2 && number1 > number3) {
            first = true;
        } else if (number2 > number1 && number2 > number3) {
            second = true;
        } else {
            third = true;
        }
        System.out.println("Is the first number the largest? " + (first ? "Yes" : "No"));
        System.out.println("Is the second number the largest? " + (second ? "Yes" : "No"));
        System.out.println("Is the third number the largest? " + (third ? "Yes" : "No"));
    }
}