/*18/05/2026*/

/*102. Rotate Array left*/

import java.util.Scanner;


public class Day6Q102 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size: ");
        int n = sc.nextInt();

        int arr[] = new int[n];

        System.out.println("Enter array elements:");

        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter rotate value: ");
        int k = sc.nextInt();

        for(int i = 0; i < k; i++) {

            int last = arr[n - 1];

            for(int j = n - 1; j > 0; j--) {
                arr[j] = arr[j - 1];
            }

            arr[0] = last;
        }

        System.out.println("Array after right rotation:");

        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}