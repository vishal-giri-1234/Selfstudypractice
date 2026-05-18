/*date 15/05/2026 */
/*Q68 Find column sum  */

import java.util.*;

public class Day4Q68 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        
        for (int j = 0; j < a[0].length; j++) {

            int sum = 0;

            for (int i = 0; i < a.length; i++) {
                sum = sum + a[i][j];
            }

            System.out.println("col" + (j + 1) + " Sum = " + sum);
        }
    }
}

