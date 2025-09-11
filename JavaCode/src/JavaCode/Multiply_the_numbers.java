package JavaCode;

import java.util.Scanner;

public class Multiply_the_numbers {

	public static void main(String[] args) {
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the value");
		int num=sc.nextInt();
		int mul=1;
		
		while(num>0)
		{
			mul=mul*(num%10);
			num=num/10;
		}
		System.out.println("Multiplication is : "+mul);
		
		
		
	}

}
