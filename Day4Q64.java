/*date 15/05/2026 */
/*Q 64 Transpose a matrix  */

import java.util.*;

public class Day4Q64 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];
        

        System.out.println("Enter the first matrix");
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                  a[i][j]=a[j][i];
                

            }
        }
		 for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a.length; j++) {
                 System.out.print(a[j][i]+" ");
                

            }
			System.out.println();
        }

	}  
    
}