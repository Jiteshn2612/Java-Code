package JavaCode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Rotate_number_lastComeFirest_cycle {

	public static void main(String[] args) {
	
		List<Integer> list=new ArrayList<>(Arrays.asList(1,2,3,4,5));
		
		int n=list.size();
		
		for(int i=0; i<=n-1; i++)
		{
			int last=list.remove(n-1);
			list.add(0,last);
			System.out.println(list);
		}
	
	}
}
