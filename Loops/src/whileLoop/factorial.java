package whileLoop;

public class factorial {
public static void main(String[] args) {
	
	int number = 6;
	int Factorial = 1;
	
	while(number > 0) {
		Factorial *= number;
		number--;
	}
	System.out.println("Factorial number of the Six: " + Factorial);
}
}
