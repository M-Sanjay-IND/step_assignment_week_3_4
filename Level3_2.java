import java.util.Scanner;

public class Level3_2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter year: ");
        int year = inp.nextInt();
        inp.close();
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0) && year >= 1582) {
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is not a leap year.");
        }
    }
}