package JavaCode;

import java.util.Scanner;

public class Palindrome_String {

	public static void main(String[] args) {
		@SuppressWarnings("resource")
		Scanner sc1=new Scanner(System.in);
		String str=sc1.next();
		String orgstr=str;
		String rev="";

		char a[]=str.toCharArray();
		int len=a.length;
		
		for(int i=len-1; i>=0; i--)
		{
			rev=rev+a[i];
		}
		System.out.println(rev);
		
		if(orgstr.equals(rev))
		{
			System.out.println(orgstr +" is palindrome string");
		}
		else
		{
			System.out.println(orgstr +" is not palindrome string");
		}
		
		/*int len=str.length();
		for(int i=len-1;i>=0;i--)
		{
			rev=rev+str.charAt(i);
		}
		System.out.println(rev);
		if(org_str.equals(rev))
		{
			System.out.println(org_str+ "is palindrome string");
		}else {
			System.out.println(org_str +" is not palindrome string");
		}
		*/
		
		
	}

}
