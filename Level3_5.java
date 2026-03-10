import java.util.Scanner;

public class Level3_5 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = inp.nextInt();
        inp.close();
        int sum = 0;
        int temp = n;
        int dig;
        while (temp > 0) {
            dig = temp % 10;
            sum += dig * dig * dig;
            temp /= 10;
        }
        if (sum == n) {
            System.out.println("The number is an Armstrong number.");
        } else {
            System.out.println("The number is not an Armstrong number.");
        }
    }
}
