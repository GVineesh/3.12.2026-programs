

import java.util.Scanner;

public class Hexatodescimal{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal number: ");
        int num1 = sc.nextInt(16);

        System.out.print("Enter second hexadecimal number: ");
        int num2 = sc.nextInt(16);

        int sum = num1 + num2;

        System.out.printf("Sum in Decimal = %d", sum);

        sc.close();
    }
}

