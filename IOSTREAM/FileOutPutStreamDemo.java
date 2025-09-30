package IOSTREAM;
import java.io.*;
public class FileOutPutStreamDemo {
	public static void main(String[] args) throws IOException{
		FileOutputStream fos = new FileOutputStream("abc.txt");
		BufferedOutputStream bos = new BufferedOutputStream(fos);
        String str = "Manoj works at Wipro \r\n"
        		+ "Katari works at Wipro \r\n"
        		+ "Sureka works at Wipro \r\n"
        		+ "Harish works at Wipro \r\n"
        		+ "Anitha works at Wipro \r\n"
        		+ "Janani works at Wipro \r\n"
        		;   
        fos.write(str.getBytes());
        System.out.println("created");
        fos.close();
	}
}
