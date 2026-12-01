public class FractionDriver {
	
	public static void main(String args[]) {
		Fraction f1 = new Fraction();
		Fraction f2 = new Fraction(1,3);
		Fraction f3 = new Fraction("5/5");
		Fraction f4 = new Fraction(f3);
		
		Fraction answer = Fraction.subtract(f2, f3);
		System.out.println(answer);
	}
}
