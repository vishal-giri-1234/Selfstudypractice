/*date 15/05/2026 */
/*Q  74 Check lower triangular matrix */

import java.util.*;

public class Day4Q74 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];
        boolean flag = true;

        System.out.println("Enter matrix:");

   
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 3; i++) {
            for (int j = i+1; j < 3; j++) {

                if (a[i][j] != 0) {
                    flag = false;
                }
            }
        }

        if (flag)
            System.out.println(" lower triangular Matrix");
        else
            System.out.println("Not  lower triangular Matrix");
    }
}