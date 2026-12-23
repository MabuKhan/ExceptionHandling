package Exceptionhandling;

public class dividebyZero {
	public static void main(String[] args) {
		try {
			int a=10;
			int b=0;
			int c=a/b;
			System.out.println(c);
		}
		catch(Exception e) {
			System.out.println("can't divide by Zero");
			System.out.println(e.getMessage());
		}
	}
}
