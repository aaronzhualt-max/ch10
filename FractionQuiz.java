import java.util.Random;
public class Fraction {
	Random rand = new Random();
	//instance variables (attributes, fields)
	private int numerator, denominator;
	
	//constructors
	public Fraction () {
		numerator = rand.nextInt(9) + 1;
		denominator = rand.nextInt(9) + 1;
	}
	
	public Fraction(int n, int d) { //parameterized constructor
		setNum(n);
		setDenom(d);
	}
	
	public Fraction(String str) { //constructor that takes 1 String parameter that represents a fraction using a forward slash character, such as “100/3” or “7/8”
		String n = str.substring(0, str.indexOf("/"));
		String d = str.substring(str.indexOf("/") + 1);
		numerator = Integer.parseInt(n);
		setDenom(Integer.parseInt(d)); //mutator method to verify if denominator != 0
	}
	
	public Fraction(Fraction f) { //constructor that takes a Fraction object as a parameter and creates a new fraction that has the same numerator and denominator
		numerator = f.getNum();
		denominator = f.getDenom();
		
	}
	//behaviour methods (accessor, mutator, helper)
	public int getNum() {
		return numerator;
	}
	
	public int getDenom() {
		return denominator;
	}
	
	public String toString() {
		return numerator + "/" + denominator;
	}
	public boolean equals(Fraction f) {
		return numerator == f.getNum() && denominator == f.getDenom();
	}
	//Mutator methods
	public void setNum ( int n ) {
		numerator = n;
	}
	public void setDenom ( int d ) {
		if (d != 0) {
			denominator = d;
		} else {
			denominator = 1;
			System.out.println("Error: denominator cannot be zero");
		}
	}
	public static int getGcf(int a, int b) {
		a = Math.abs(a);
		b = Math.abs(b);
		while (b != 0) {
			int temp = b;
			b = a % b;
			a = temp;
		}
		return a;
	}
	public double toDouble() {
		double result = (double)numerator / denominator;
		return result;
	}
	public static Fraction reduce(Fraction f) {
		int n = f.getNum();
		int d = f.getDenom();
		int gcf = getGcf(n, d);   // denominator is never 0, so gcf >= 1
		n /= gcf;
		d /= gcf;
		if (d < 0) {	// keep the sign on the numerator
			n = -n;
			d = -d;
		}
		return new Fraction(n, d);
	}
	
	
	public static Fraction mult (Fraction a, Fraction b) {
		int n  = a.getNum() * b.getNum();
		int d = a.getDenom() * b.getDenom();
		Fraction answer = reduce(new Fraction(n, d));
		return answer;
	}
	public static Fraction divide (Fraction a, Fraction b) {
		int n  = a.getNum() * b.getDenom();
		int d = a.getDenom() * b.getNum();
		Fraction answer = reduce(new Fraction(n, d));
		return answer;
	}
	public static Fraction add (Fraction a, Fraction b) {
		int n  = (a.getNum() * b.getDenom()) + (b.getNum() * a.getDenom());
		int d = (a.getDenom() * b.getDenom());
		Fraction answer = reduce(new Fraction(n, d));
		return answer;
	}
	public static Fraction subtract (Fraction a, Fraction b) {
		int n  = (a.getNum() * b.getDenom()) - (b.getNum() * a.getDenom());
		int d = (a.getDenom() * b.getDenom());
		Fraction answer = reduce(new Fraction(n, d));
		return answer;
	}
}

