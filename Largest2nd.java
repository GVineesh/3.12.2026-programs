import java.util.Arrays;
import java.util.Scanner;
public class Largest2nd {
    public static void main(String[] args) {

        
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter " + n + " elements:");        
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);

        int l = arr[arr.length - 2];

        System.out.println("Second largest element is: " + l);
    }
}