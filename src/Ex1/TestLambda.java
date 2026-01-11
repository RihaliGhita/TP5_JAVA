package Ex1;

public class TestLambda {
	public static void main(String[] args) {
		 Operation addition = (x, y) -> x + y;
		 System.out.println("5 + 3 = " + addition.calculer(5, 3));
		 Operation soustraction= (x,y) -> x - y;
		 System.out.println("7-2 =" + soustraction.calculer(7, 2));
		 Operation multiplication = (x, y) -> x * y;
		 System.out.println("6*6 =" + multiplication.calculer(6,6));
		 Operation division =(x,y) -> x/y;
		 try {
				int x=16;
				int y=4;
			System.out.println(division.calculer(x, y));
			 
		 }catch(ArithmeticException e) {
			 System.out.println("Erreur : division par zéro");
		 }
	}
}
