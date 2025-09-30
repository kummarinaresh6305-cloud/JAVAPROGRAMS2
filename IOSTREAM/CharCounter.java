package IOSTREAM;
import java.io.*;
import java.util.Scanner;

public class CharCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String filename = "file.txt";
        try {
            FileOutputStream fos = new FileOutputStream(filename);
            System.out.println("Enter text to write into file (end with '~'):");

            char ch;
            while ((ch = sc.next().charAt(0)) != '~') {
                fos.write(ch);
            }
            fos.close();
        }
        catch(Exception e)
        {
        	e.printStackTrace();
        }

        sc.close();
    }
}