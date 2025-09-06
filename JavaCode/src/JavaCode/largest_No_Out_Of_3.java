package JavaCode;

import java.util.Scanner;

public class largest_No_Out_Of_3 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter 1st value");
		int a=sc.nextInt();
		
		System.out.println("Enter 2nd value");
		int b=sc.nextInt();
		
		System.out.println("Enter 3rd value");
		int c=sc.nextInt();
		
		int largest;
		
		if(a>=b && a>=c)
		{
			largest=a;
		}else 
		{
			if(b>=a && b>=c)
			{
				largest=b;
			}
			else {
				largest=c;
			}
		}
		System.out.println("Largest value is " +largest);
	}

}
