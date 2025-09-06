package JavaCode;

public class Sum_Of_Digits_In_Number {

	public static void main(String[] args) {
		
		int num=1234;
		int sum=0;
		while(num>0)		//1234	//123	12	1	0
		{
			sum=sum+num%10;	//4		//3		2	1	EndLoop
			num=num/10;		//123	//12	1	0	
		}
		System.out.println("Total of digits : " +sum);
		
	}

}
