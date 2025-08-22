
package assignment5;
import java.util.Scanner;
public class Exercise10 {
    public static void main(String[] args) {
        int height;
        Scanner n = new Scanner(System.in);
        System.out.print("Enter the height: ");
        height = n.nextInt();
        for( int i = 1; i <= height; i++){
            for (int j = 1; j <= height - i; j++) System.out.print(" ");
                for (int k = 1; k <= 2*i-1; k++) System.out.print("*");
                System.out.println("");
        }
    }
}
