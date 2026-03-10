import java.util.Scanner;

public class Level2_2 {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        System.out.print("Enter salary: ");
        float salary = inp.nextFloat();
        System.out.print("Enter years of service: ");
        int years = inp.nextInt();
        inp.close();
        if (years > 5) {
            salary += salary * 0.05;
        }
        System.out.println("Updated salary: " + salary);
    }
}
