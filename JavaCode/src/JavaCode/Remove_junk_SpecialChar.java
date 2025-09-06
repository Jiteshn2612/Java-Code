package JavaCode;

public class Remove_junk_SpecialChar {

	public static void main(String[] args) {
		
		String s= "Hi %$# team %%$$ is &%&%& This OK";
		String s1=s.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s1);
		
	}

}
