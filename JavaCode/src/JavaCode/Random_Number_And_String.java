package JavaCode;

import java.util.Random;



public class Random_Number_And_String {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {
		
		Random rnd=new Random();
		int rnum=rnd.nextInt(100);
		
		
		System.out.println(rnum);
		
		
	//	String randnum=RandomStringUtils.randomNumeric(5);
	//	System.out.println(randnum);
		
	//	String rstr=RandomStringUtils.randomAlphabetic(8);
	//	System.out.println(rstr);
	}

}
