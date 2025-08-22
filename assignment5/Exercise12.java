
package assignment5;
import java.util.Scanner;
public class Exercise12 {
     public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("- Enter an number: ");
        int n = s.nextInt();
        boolean check = false;
        if (n==2) check = true;
        if (n < 2) {
            check=false;
        } else {
            for (int i = 2; i <= Math.sqrt(n); i++) {
                if (n % i == 0) {
                    check=false;
                } else {
                   check=true;
                }
            }
        }
        if (check) System.out.println("-> " + n + " is a prime number ");
        else System.out.println("-> " + n + " is not a prime number ");
    }
}
