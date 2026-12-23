
package Exceptionhandling;
import java.io.*;
public class UNcheckedException {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("student.txt");
		System.out.println("file opened");
		file.close();
	}catch (FileNotFoundException e) {
        System.out.println("File not found");

    } catch (IOException e) {
        System.out.println("Error closing file");
    }finally {
    	System.out.println("code completed");
    }
}
}