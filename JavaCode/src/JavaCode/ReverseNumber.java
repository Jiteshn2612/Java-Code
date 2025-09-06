package JavaCode;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number");
		int num=sc.nextInt();
		
	//Approach 1-- using Althorisum
		int rev=0;
		while(num!=0)
		{
			rev=rev*10+num%10;   //1) 0+0=0 
			num= num/10;			// num=
		}
		   
	//Approach 2	using StringBuffer class
	/*	StringBuffer sb=new StringBuffer(String.valueOf(num));
		StringBuffer rev=sb.reverse();	*/
		
	//Approach 3--StringBuilder Class	
		/*StringBuilder sbl=new StringBuilder();
		sbl.append(num);
		StringBuilder rev=sbl.reverse();
		*/
	
		
		System.out.println(rev);
		
	}

}
