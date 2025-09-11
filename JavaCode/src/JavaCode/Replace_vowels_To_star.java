package JavaCode;

import java.util.Scanner;

public class Replace_vowels_To_star {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the String :-");
		String str=sc.nextLine();
		
		String res=str.replaceAll("[AEIOUaeiou]", "*");
		
		System.out.println("Before replace vowel :-  "+str);
		System.out.println("After replace vowel:-   "+res);
		
		
		
	}

}
