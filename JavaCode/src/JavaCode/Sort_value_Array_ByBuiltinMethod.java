package JavaCode;

import java.util.Arrays;

public class Sort_value_Array_ByBuiltinMethod {

	public static void main(String[] args) {
		
		int a[]= {20,10,50,40,30};
		
	//Approach
		System.out.println("Arrays before sorting "+Arrays.toString(a));
		Arrays.sort(a);
		System.out.println("Arrays after sorting "+Arrays.toString(a));
	//Approach
		System.out.println("Arrays before sorting "+Arrays.toString(a));
		Arrays.parallelSort(a);
		System.out.println("Arrays after sorting "+Arrays.toString(a));

	}

}
