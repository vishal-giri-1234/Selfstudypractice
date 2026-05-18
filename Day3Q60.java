/*date 14/05/2026 */

/*Q60 Recursive sum of digits  */

import java.util.*;
public class Day3Q60{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the digits");
		int n=sc.nextInt();
	           int  ans =sumOfDigits(n);
			   System.out.println(ans);
		
		}
		public static int sumOfDigits(int n) {

        if (n == 0) {
            return 0;
        }

        return (n % 10) + sumOfDigits(n / 10);
		}
		
		}