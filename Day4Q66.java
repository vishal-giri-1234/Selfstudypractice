/*date 15/05/2026 */
/*Q 66 Print boundary elements */

import java.util.*;

public class Day4Q66 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];
        

        System.out.println("Enter the matrix");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
		for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
if (i == 0 || j == 0 || i == a.length - 1 || j == a.length - 1) {
                        System.out.print(a[i][j]+" ");
						}
			}
			System.out.println();
			}
			
			}
			}
		