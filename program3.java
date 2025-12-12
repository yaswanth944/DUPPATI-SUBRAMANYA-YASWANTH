import java.util.Scanner;

public class program3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = sc.nextInt();

        // Find the largest odd number <= a
        int limit = (a % 2 == 0) ? a - 1 : a;

        // Print odd numbers up to limit
        for (int i = 1; i <= limit; i += 2) {
            System.out.print(i);
            if (i + 2 <= limit) {
                System.out.print(", ");
            }
        }

        sc.close();
    }
}
