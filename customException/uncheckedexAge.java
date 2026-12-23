package customException;
class InvalidAgeException extends RuntimeException{
	 InvalidAgeException(String message){
		 super(message);
	 }
}
public class uncheckedexAge {
static void checkAge(int age) {
	if(age<18) {
		throw new InvalidAgeException("Age must be 18 or above");
	}
	System.out.println("verified");
}
public static void main(String[] args) {
	try {
		checkAge(15);
	}
	catch( InvalidAgeException e) {
		System.out.println(e.toString());
	}
}
}
