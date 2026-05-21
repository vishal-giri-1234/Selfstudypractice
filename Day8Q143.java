                }
/*20/05/2026*/

/*Q.143 Rotate matrix 90 degrees */

import java.util.Scanner;

class Day8Q143 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        System.out.print("Enter columns: ");
        int c = sc.nextInt();

        int[][] a = new int[r][c];

        System.out.println("Enter matrix elements:");

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        int flag = 0;

        for(int i = 0; i < r; i++) {
            for(int j = 0; j < c; j++) {

                if(a[i][j] == key) {
                    System.out.println("Element found");
                    flag = 1;
                }
            }
        }

        if(flag == 0) {
            System.out.println("Element not found");
        }
    }
}