/*date 15/05/2026 */
/*Q 62 mul two matrices   */

import java.util.*;

public class Day4Q63 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];
        int b[][] = new int[3][3];
        int mul[][] = new int[3][3];

        System.out.println("Enter the first matrix");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter the second matrix");
        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b.length; j++) {
                b[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {

                for (int k = 0; k < a.length; k++) {
                    mul[i][j] += a[i][k] * b[k][j];
                }

            }
        }

        System.out.println("Multiplication Matrix");

        for (int i = 0; i < mul.length; i++) {
            for (int j = 0; j < mul.length; j++) {
                System.out.print(mul[i][j] + " ");
            }
            System.out.println();
        }
    }
}