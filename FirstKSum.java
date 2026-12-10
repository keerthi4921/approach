
import java.util.Scanner;

public class FirstKSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];
        int[] prefix = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        prefix[0] = arr[0];

        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        System.out.println("Enter K:");
        int k = sc.nextInt();

        if (k < 1 || k > n) {
            System.out.println("Invalid K");
        } else {
            System.out.println("Sum of first K elements: "
                    + prefix[k - 1]);
        }

        sc.close();
    }
}
