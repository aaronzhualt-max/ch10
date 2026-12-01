import java.util.Scanner;
import java.util.Random;
public class FractionQuiz {
	public static void main(String args[]) {
		Random rand = new Random();
		String[] operators = {"+", "-", "*", "/"};
		
		Scanner in = new Scanner(System.in);
		
		Fraction computerF1 = new Fraction();
		Fraction computerF2 = new Fraction();
		int map = rand.nextInt(4);
		
		System.out.println("Let the Fraction Quiz Begin. Answers should be in lowest terms. Good luck!");
		System.out.println("What is " + computerF1 + " " + operators[map] + " " + computerF2 + "?");
		
		String input = in.nextLine();
		Fraction userF = new Fraction(input);
		Fraction answer = new Fraction(1, 1);
		
		if (operators[map].equals("+")) {
			answer = Fraction.add(computerF1, computerF2);
		} else if (operators[map].equals("-")) {
			answer = Fraction.subtract(computerF1, computerF2);
		} else if (operators[map].equals("*")) {
			answer = Fraction.mult(computerF1, computerF2);
		} else {
			answer = Fraction.divide(computerF1, computerF2);
		}
		
		if (userF.equals(answer)) {
			System.out.println("Correct!");
		} else {
			System.out.println("Wrong, the answer was " + answer);
		}
		
		map = rand.nextInt(4);
		computerF1 = new Fraction();
		computerF2 = new Fraction();
		System.out.println("What is " + computerF1 + " " + operators[map] + " " + computerF2 + "?");
		input = in.nextLine();
		userF = new Fraction(input);
		answer = new Fraction(1, 1);
		if (operators[map].equals("+")) {
			answer = Fraction.add(computerF1, computerF2);
		} else if (operators[map].equals("-")) {
			answer = Fraction.subtract(computerF1, computerF2);
		} else if (operators[map].equals("*")) {
			answer = Fraction.mult(computerF1, computerF2);
		} else {
			answer = Fraction.divide(computerF1, computerF2);
		}
		if (userF.equals(answer)) {
			System.out.println("Correct!");
		} else {
			System.out.println("Wrong, the answer was " + answer);
		}
		
		map = rand.nextInt(4);
		computerF1 = new Fraction();
		computerF2 = new Fraction();
		System.out.println("What is " + computerF1 + " " + operators[map] + " " + computerF2 + "?");
		input = in.nextLine();
		userF = new Fraction(input);
		answer = new Fraction(1, 1);
		if (operators[map].equals("+")) {
			answer = Fraction.add(computerF1, computerF2);
		} else if (operators[map].equals("-")) {
			answer = Fraction.subtract(computerF1, computerF2);
		} else if (operators[map].equals("*")) {
			answer = Fraction.mult(computerF1, computerF2);
		} else {
			answer = Fraction.divide(computerF1, computerF2);
		}
		if (userF.equals(answer)) {
			System.out.println("Correct!");
		} else {
			System.out.println("Wrong, the answer was " + answer);
		}
	}
}

