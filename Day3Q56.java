/*date 14/05/2026 */

/*Q56 check palindrome  */

import java.util.*;
public class Day3Q56{
	public static void main (String[]args){
		Scanner sc= new Scanner (System.in);
		System.out.println("enter the string");
	    String str=sc.nextLine();
	     boolean ans=ispalindrome(str,0, str.length() - 1);
		 if(ans){
			 System.out.println("palindrome");
		 }
		 else{
			 System.out.println("not palindrome");
		 }
	
		 
		}
	 public static boolean ispalindrome(String str, int start,int end){
		if(start>=end){
			return true ;
		}
		if(str.charAt(start)!=str.charAt(end)){
			return false;
		}
		return ispalindrome(str,start+1,end-1);
	 }
}

