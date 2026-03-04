import java.util.Scanner;

public class Level1_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter no of numbers to be added(natural number): ");
        int n = input.nextInt();
        input.close();
        if (n <= 0) {
            System.out.println("The number " + n + " is not a natural number");
        } else {
            System.out.println("The sum of " + n + " natural numbers is " + (n * (n + 1) / 2));
        }

    }
}
