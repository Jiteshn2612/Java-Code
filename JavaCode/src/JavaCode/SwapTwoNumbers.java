package JavaCode;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		
		int a=60,b=20;
		System.out.println("Before Swapping "+a+"  "+b);
	//Approach 1-- Take t as temporary variable
		//int t=a;  //10
		//	a=b;  //20 = a
		//	b=t;  //10 = b
	//Approach 2== using + - &
		/*  a=a+b;	//10+20=30
			b=a-b;	//30-20=10
			a=a-b;	//30-10=20 */
	//Approach 3	using * and /	A and b does not zero then only it work
		/*	a=a*b;	//10*20=200
			b=a/b;	//200/20=10
			a=a/b;	//200/10=20		*/
	//Approach 4
		b=a+b-(a=b);
			
	System.out.println("After swapping " +a+ "  "+b);
		
		
	}

}
