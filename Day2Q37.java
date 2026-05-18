/*date 13/05/2026 */

/*Q37 Find common elements in two arrays*/

import java.util.*;

public class Day2Q37 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first size");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the 1 array values");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }System.out.println("Enter the second size");
        int m = sc.nextInt();

        int b[] = new int[m];

        System.out.println("Enter the 2 array values");
        for (int i = 0; i < m; i++) {
            b[i] = sc.nextInt();
        }
       System.out.println("Common elements are:");
          for (int i = 0; i < n; i++) {
        for (int j = 0; j < m; j++) {
              if (a[i] == b[j]) {
                    System.out.println(a[i]);
                    break;
                }
            }
        }
    }
}