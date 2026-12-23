package Exceptionhandling;
public class mutiplecatchblocks {
	public static void main(String[] args) {
	try{
		int a=10/2;
		int arr[]= {10,20,30,40};
		System.out.println(arr[2]);
}
	catch(ArithmeticException e) {
		System.out.println("Arithmetic Exception");
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println(e.getMessage());
	}
	catch(Exception e) {
		System.out.println("General Error");
	}
}
}
