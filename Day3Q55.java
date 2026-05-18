/*date 14/05/2026 */

/*Q55 Recursive reverse string  */

import java.util.*;
public class Day3Q55{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the string");
	    String str=sc.nextLine();
	     reverse(str, str.length() - 1);
	
		 
		}
	 public static void reverse(String str, int index){
		if(index<0){
			return ;
		}
		System.out.print(str.charAt(index));
		reverse(str,index-1);
	 }
}

