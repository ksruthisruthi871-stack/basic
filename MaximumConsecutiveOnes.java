import java.util.Scanner;

public class MaximumConsecutiveOnes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter only 0s and 1s:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int count = 0;
        int maxCount = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] == 1) {
                count++;

                if (count > maxCount) {
                    maxCount = count;
                }

            } else {
                count = 0;
            }
        }

        System.out.println("Maximum Consecutive Ones = " + maxCount);
    }
}