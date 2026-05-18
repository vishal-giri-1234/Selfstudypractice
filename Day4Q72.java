/*date 15/05/2026 */
/*Q  72 Check symmetric matrix  */


import java.util.*;

public class Day4Q72 {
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
            for (int j = 0; j < 3; j++) {

                if (a[i][j] != a[j][i]) {
                    flag = false;
                }
            }
        }

        if (flag)
            System.out.println("Symmetric Matrix");
        else
            System.out.println("Not Symmetric Matrix");
    }
}