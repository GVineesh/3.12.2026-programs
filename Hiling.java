import java.util.Scanner;

public class Hiling {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System .out.println("Enter the number of steps and the path string:");
        int n = sc.nextInt();
        String s = sc.next();

        int level = 0;
        int count = 0;

        for (int i = 0; i < n; i++) {

            if (s.charAt(i) == 'U') {
                level++;
            } else {
                level--;
            }

            if (level == 0 && s.charAt(i) == 'U') {
                count++;
            }
        }

        System.out.println(count);
    }
}
