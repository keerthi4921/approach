
import java.util.Scanner;

public class UpdatePrefixSum {

    static void buildPrefix(int[] arr, int[] prefix) {
        prefix[0] = arr[0];

        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
    }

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

        buildPrefix(arr, prefix);

        System.out.println("Enter index to update:");
        int index = sc.nextInt();

        if (index < 0 || index >= n) {
            System.out.println("Invalid index");
        } else {
            System.out.println("Enter new value:");
            int value = sc.nextInt();

            arr[index] = value;

            buildPrefix(arr, prefix);

            System.out.println("Updated Prefix Sum:");
            for (int i = 0; i < n; i++) {
                System.out.print(prefix[i] + " ");
            }

            System.out.println("\nEnter L and R:");
            int l = sc.nextInt();
            int r = sc.nextInt();

            if (l < 0 || r >= n || l > r) {
                System.out.println("Invalid range");
            } else {
                int sum;

                if (l == 0) {
                    sum = prefix[r];
                } else {
                    sum = prefix[r] - prefix[l - 1];
                }

                System.out.println("Range Sum: " + sum);
            }
        }

        sc.close();
    }
}
