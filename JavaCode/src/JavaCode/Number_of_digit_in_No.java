package JavaCode;

import java.util.Scanner;

public class Number_of_digit_in_No {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
	/*	try
		{
		int num=sc.nextInt();
		int count=0;
		while(num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println("Total digits :" +count);
		}
		finally {
		sc.close();
		}
		*/
		int num=sc.nextInt();
		int count=0;
		while(num>0)
		{
			num=num/10;
			count++;
		}
		System.out.println("Total digits :" +count);
	}

}
