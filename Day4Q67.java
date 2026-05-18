/*date 15/05/2026 */
/*Q67 Find row sum  */

import java.util.*;

public class Day4Q67 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        // Row Sum
        for (int i = 0; i < a.length; i++) {

            int sum = 0;

            for (int j = 0; j < a[0].length; j++) {
                sum = sum + a[i][j];
            }

            System.out.println("Row " + (i + 1) + " Sum = " + sum);
        }
    }
}

