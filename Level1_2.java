import java.util.Scanner;

public class Level1_2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int number1 = input.nextInt();
        System.out.print("Enter 2nd number: ");
        int number2 = input.nextInt();
        System.out.print("Enter 3rd number: ");
        int number3 = input.nextInt();
        input.close();
        if (number1 < number2 && number1 < number3) {
            System.out.println("Is the first number the smallest? Yes");
        } else {
            System.out.println("Is the first number the smallest? No");
        }
    }
}
