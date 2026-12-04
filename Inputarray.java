
import java.util.Scanner;

public class Inputarray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[10];

        System.out.println("Enter first 5 numbers:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("First 5 elements:");

        for(int i = 0; i < 5; i++) {
            System.out.println(a[i]);
        }

        System.out.println("Enter another 5 numbers:");

        for(int i = 5; i < 10; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("All 10 elements:");

        for(int i = 0; i < 10; i++) {
            System.out.println(a[i]);
        }
    }
}
