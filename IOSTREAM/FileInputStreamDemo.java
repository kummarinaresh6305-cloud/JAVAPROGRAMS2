package IOSTREAM;
import java.io.*;
public class FileInputStreamDemo {
	public static void main(String[] args) throws IOException {
		FileInputStream fis = new FileInputStream("aaa.txt");
		int size = fis.available();
		byte[] buffer = new byte[size];
		fis.read(buffer);
		String str =new String(buffer);
		System.out.println(str);
		fis.close();
	}
}
