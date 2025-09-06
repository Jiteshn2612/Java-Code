package JavaCode;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class read_data_text_file {

	public static void main(String[] args) throws IOException {
		FileReader fr = new FileReader("path of file");
		BufferedReader br= new BufferedReader(fr);
		
		String str;
		while((str=br.readLine())!=null)
		{
			System.out.println(str);
		}
		br.close();
		
		
	}

}
