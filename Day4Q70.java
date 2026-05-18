/*date 15/05/2026 */
/*Q 70Find smallest element in matri  */

import java.util.*;

public class Day4Q70{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a[][] = new int[3][3];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                a[i][j] = sc.nextInt();
            }
        }
	int min=a[0][0];
	for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
				if(a[i][j]<min){
					min=a[i][j];
				}
			}
	     }
		 System.out.println("min"+min);
	}
}
	