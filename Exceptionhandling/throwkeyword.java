package Exceptionhandling;
import java.util.Scanner;
public class throwkeyword {
public static void main(String[] args) {
	System.out.println("enter age:");
	Scanner sc=new Scanner(System.in);
	int age=sc.nextInt();
	if(age<18) {
		throw new ArithmeticException("not elgible to vote");
	}
	System.out.println("eligible to vote");
}
}