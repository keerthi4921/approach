
import java.util.Scanner;

public class LeftRightSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        int total = 0;

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            total += arr[i];
        }

        int leftSum = 0;

        System.out.println("Index  LeftSum  RightSum");

        for (int i = 0; i < n; i++) {
            int rightSum = total - leftSum - arr[i];

            System.out.println(i + "       "
                    + leftSum + "        " + rightSum);

            leftSum += arr[i];
        }

        sc.close();
    }
}
