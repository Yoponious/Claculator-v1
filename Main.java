/******************************************************************************

Welcome to GDB Online.
GDB online is an online compiler and debugger tool for C, C++, Python, Java, PHP, Ruby, Perl,
C#, OCaml, VB, Swift, Pascal, Fortran, Haskell, Objective-C, Assembly, HTML, CSS, JS, SQLite, Prolog.
Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner input = new Scanner (System.in);
		System.out.println("Enter a Number");
		double num1 = input.nextDouble();
		System.out.println("Enter another Number");
		double num2 = input.nextDouble();
		System.out.println("Enter a Mathematical Operation (+,-,*,/)");
		char operation = input.next().charAt(0);
		if (operation == '+'){
		System.out.println(num1 + num2);
	}
	else if (operation == '-'){
	    System.out.println(num1 - num2);
	}
	else if (operation == '*'){
	    System.out.println(num1 * num2);
	}
	else if (operation == '/'){
	    System.out.println(num1 / num2);
	}
	System.out.println("Thx for using my calculator!!!");
	}
}
