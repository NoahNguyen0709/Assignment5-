
package assignment5;
import java.util.Scanner;
import java.util.*;
public class Exercise11 {
    public static void main(String[] args) {
        Random n = new Random();
        int ss, xx;
        int count = 0;
        do{
            xx = n.nextInt(6) + 1;
            ss = n.nextInt(6) + 1;
            count++;
            System.out.println("Roll " + count + ": " + ss + " and " + xx);
        }while (xx != ss);
        System.out.println("You rolled doubles after " + count + " tries");
    }
}
