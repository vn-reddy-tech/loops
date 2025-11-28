
public class Dowhile {
public static void main(String[] args) {
	
	int N = 3;
	int M = 5;
	
	int FactorialN = 1;
	int FactorialM = 1;
	int i = 1;
	do {
     FactorialN *= i;
     i++;
	}while(i <= N);
	
	
	i = 1;
	
	do {
		FactorialM *= i;
		i++;
	}while(i <= M);
	
	System.out.println("Factorial N value: " + FactorialN);
	System.out.println("Factorial M value: " + FactorialM);
}
}
