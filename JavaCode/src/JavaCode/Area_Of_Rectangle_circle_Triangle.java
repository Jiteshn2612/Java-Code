package JavaCode;

import java.util.Scanner;

public class Area_Of_Rectangle_circle_Triangle {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("chose shape");
		System.out.println("1. Rectangle (Area)");
		System.out.println("2. Circle (Area)");
		System.out.println("3. Triangle (Area)");
		int choice =sc.nextInt();
		
		switch(choice) {
		
		case 1: 
			System.out.println("Enter length");
			double len=sc.nextDouble();
			System.out.println("Enter width");
			double wid=sc.nextDouble();
			System.out.println("Area of rectangle "+(len*wid));
			break;
		case 2:
			System.out.println("Enter redius");
			double rad=sc.nextDouble();
			System.out.println("Area of radius is "+(Math.PI*rad*rad));
			break;
		case 3:
			System.out.println("Enter width");
			double width=sc.nextDouble();
			System.out.println("Enter height");
			double ht=sc.nextDouble();
			System.out.println("Area of Trianle is "+(0.5*width*ht));
		default:
			System.out.println("Invalid input");
		
		}

		
		
		
		
	}

}
