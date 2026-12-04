import java.util.Scanner;

public class LeftShift {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[] = new int[5];

        System.out.println("Enter 5 elements:");

        for(int i = 0; i < 5; i++) {
            a[i] = sc.nextInt();
        }

        int temp = a[0];

        for(int i = 0; i < 4; i++) {
            a[i] = a[i + 1];
        }

        a[4] = temp;

        System.out.println("Left shifted array:");

        for(int i = 0; i < 5; i++) {
            System.out.print(a[i] + " ");
        }
    }
}